package nph.zen.vopy.ui

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.ImageLoader
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import nph.zen.vopy.models.Exercise
import nph.zen.vopy.repository.ExerciseRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val context = LocalContext.current
    val tabs = listOf("Push", "Pull", "Leg")

    var selectedTabIndex by remember { mutableStateOf(0) }
    var zoomedExercise by remember { mutableStateOf<Exercise?>(null) }

    // Khai báo biến state để điều khiển việc bật/tắt cửa sổ Info
    var showInfoDialog by remember { mutableStateOf(false) }

    val allExercises = remember { ExerciseRepository.loadExercisesFromAssets(context) }

    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                if (Build.VERSION.SDK_INT >= 28) {
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            }
            .build()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black, // Ép nền chính thành đen tuyền
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "VoPY", fontWeight = FontWeight.Bold, color = Color.White)
                },
                actions = {
                    // Phần tử nằm góc trên phải của thanh tiêu đề
                    Text(
                        text = "info",
                        color = Color.White,
                        modifier = Modifier
                            .clickable { showInfoDialog = true } // Bấm vào sẽ mở Dialog
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.Black // Ép nền thanh tab thành đen tuyền
            ) {
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        icon = { },
                        label = { Text(text = title) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedTextColor = Color.White,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color.DarkGray // Màu của bọt khí khi một tab được chọn
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        val currentCategory = tabs[selectedTabIndex]
        val filteredExercises = allExercises.filter { it.category == currentCategory }

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.Black) // Lót thêm nền đen dưới lưới ảnh
        ) {
            ExerciseGrid(
                exercises = filteredExercises,
                imageLoader = imageLoader,
                onExerciseClick = { exercise -> zoomedExercise = exercise }
            )
        }
    }

    // Hiển thị khung ảnh phóng to
    zoomedExercise?.let { exercise ->
        ExerciseDetailDialog(
            exercise = exercise,
            imageLoader = imageLoader,
            onDismiss = { zoomedExercise = null }
        )
    }

    // Giao diện cửa sổ Info hiển thị khi nút info được bấm
    if (showInfoDialog) {
        Dialog(onDismissRequest = { showInfoDialog = false }) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                // Sử dụng màu xám tối (DarkGray) để khung Info tách biệt với nền app đen tuyền
                color = Color(0xFF1E1E1E),
                contentColor = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally // Canh giữa toàn bộ chữ theo chiều ngang
                ) {
                    Text(text = "by Nguyễn Phương Huy", textAlign = TextAlign.Center)
                    Text(text = "(zenoue)", textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(16.dp)) // Tạo khoảng trống giữa các đoạn
                    Text(text = "gif by BURNFIT", textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "VoPhiYen in my mind.", textAlign = TextAlign.Center)
                }
            }
        }
    }
}