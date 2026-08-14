package nph.zen.vopy.repository

import android.content.Context
import nph.zen.vopy.models.Exercise

// Bọc vào object để gọi tường minh hơn, tránh lỗi Unresolved reference
object ExerciseRepository {
    fun loadExercisesFromAssets(context: Context): List<Exercise> {
        val exerciseList = mutableListOf<Exercise>()
        val categories = listOf("Push", "Pull", "Leg")
        val assetManager = context.assets

        for (category in categories) {
            try {
                // Đã thêm <String> để trình biên dịch hiểu rõ kiểu dữ liệu T
                val muscleGroups = assetManager.list("exercises/$category") ?: emptyArray<String>()

                for (muscleGroup in muscleGroups) {
                    if (muscleGroup.endsWith(".gif")) continue

                    // Đã thêm <String>
                    val files = assetManager.list("exercises/$category/$muscleGroup") ?: emptyArray<String>()
                    for (fileName in files) {
                        if (fileName.endsWith(".gif")) {
                            val displayName = fileName.removeSuffix(".gif")
                                .split("_")
                                .joinToString(" ") { word ->
                                    // Cách viết ngắn gọn, không bị lỗi CharCategory
                                    word.replaceFirstChar { it.uppercase() }
                                }
                            val assetPath = "file:///android_asset/exercises/$category/$muscleGroup/$fileName"
                            exerciseList.add(Exercise(displayName, assetPath, category, muscleGroup))
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return exerciseList
    }
}