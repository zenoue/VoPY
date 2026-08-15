package nph.zen.vopy.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import nph.zen.vopy.models.Exercise

@Composable
fun ExerciseDetailDialog(
    exercise: Exercise,
    imageLoader: ImageLoader,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(context)
                        .data(exercise.assetPath)
                        .build(),
                    imageLoader = imageLoader
                ),
                contentDescription = exercise.name,
                modifier = Modifier
                    .fillMaxWidth() // Phóng to chạm kịch 2 rìa ngang
                    .wrapContentHeight() // Tự động co giãn chiều cao theo tỷ lệ khung hình thật của GIF
                    .clip(RoundedCornerShape(16.dp)) // Phục hồi góc bo tròn cho ảnh lớn
                    .clickable { onDismiss() },
                contentScale = ContentScale.FillWidth // Ép hiển thị ưu tiên lấp đầy chiều rộng
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = exercise.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                if (exercise.instructions.isEmpty()) {
                    item {
                        Text(
                            text = "Không có hướng dẫn chi tiết.",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                } else {
                    itemsIndexed(exercise.instructions) { index, step ->
                        Text(
                            text = "${index + 1}. $step",
                            color = Color.White,
                            modifier = Modifier.padding(bottom = 12.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}