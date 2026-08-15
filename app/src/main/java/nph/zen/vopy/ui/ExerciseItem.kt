package nph.zen.vopy.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import nph.zen.vopy.models.Exercise

@Composable
fun ExerciseItem(
    exercise: Exercise,
    imageLoader: ImageLoader,
    onClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            // Đưa clip lên bọc cả Column để khi bấm vào, hiệu ứng gợn sóng (ripple) cũng bo tròn theo
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                ImageRequest.Builder(context)
                    .data(exercise.assetPath)
                    .crossfade(true)
                    .build(),
                imageLoader = imageLoader
            ),
            contentDescription = exercise.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp)), // Đã xóa padding ở đây để trả lại phần bo tròn dưới
            contentScale = ContentScale.Crop
        )

        // Sử dụng Spacer để đẩy chữ xuống thay vì padding, giúp không phạm vào góc bo của ảnh
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = exercise.name,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp)) // Khoảng cách nhỏ dưới đáy
    }
}