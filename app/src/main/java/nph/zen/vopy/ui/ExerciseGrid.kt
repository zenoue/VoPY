package nph.zen.vopy.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import nph.zen.vopy.models.Exercise

@Composable
fun ExerciseGrid(
    exercises: List<Exercise>,
    imageLoader: ImageLoader,
    onExerciseClick: (Exercise) -> Unit
) {
    // Nhóm danh sách các bài tập dựa vào thuộc tính muscleGroup
    val groupedExercises = exercises.groupBy { it.muscleGroup }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Duyệt qua từng nhóm cơ để render
        groupedExercises.forEach { (muscleGroup, exercisesInGroup) ->

            // Header: Hiển thị tên nhóm cơ, cho nó chiếm toàn bộ số cột (maxLineSpan)
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = muscleGroup.uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 8.dp, top = 16.dp, bottom = 8.dp)
                )
            }

            // Items: Hiển thị các bài tập trong nhóm đó dưới dạng 2 cột
            items(exercisesInGroup) { exercise ->
                ExerciseItem(
                    exercise = exercise,
                    imageLoader = imageLoader,
                    onClick = { onExerciseClick(exercise) }
                )
            }
        }
    }
}