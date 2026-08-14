package nph.zen.vopy.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import nph.zen.vopy.models.Exercise

@Composable
fun ZoomedGifDialog(
    exercise: Exercise,
    imageLoader: ImageLoader,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    // Sử dụng Dialog với usePlatformDefaultWidth = false để cho phép nội dung tràn full màn hình
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.9f)) // Phủ nền đen mờ
                .clickable(
                    // Xử lý sự kiện nhấn vào màn hình để tắt (thu nhỏ)
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null // Tắt hiệu ứng gợn sóng khi nhấn
                ) { onDismiss() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(context)
                        .data(exercise.assetPath)
                        .build(),
                    imageLoader = imageLoader
                ),
                contentDescription = exercise.name,
                // Ép kích thước ảnh mở rộng vừa với chiều ngang màn hình
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
        }
    }
}