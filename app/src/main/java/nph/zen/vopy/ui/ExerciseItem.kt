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
    // Khai báo rõ 3 tham số để ExerciseGrid có thể truyền vào đúng cách
    exercise: Exercise,
    imageLoader: ImageLoader,
    onClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            // Áp dụng sự kiện onClick vào Modifier.clickable để khi bấm vào sẽ báo ra ngoài
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                ImageRequest.Builder(context)
                    .data(exercise.assetPath)
                    .crossfade(true)
                    .build(),
                // Sử dụng imageLoader được truyền từ ngoài vào để tối ưu bộ nhớ
                imageLoader = imageLoader
            ),
            contentDescription = exercise.name,
            modifier = Modifier
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .padding(bottom = 8.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = exercise.name,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}