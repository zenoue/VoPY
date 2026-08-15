package nph.zen.vopy.repository

import android.content.Context
import nph.zen.vopy.models.Exercise
import org.json.JSONArray
import java.util.Locale

object ExerciseRepository {
    fun loadExercisesFromAssets(context: Context): List<Exercise> {
        val exerciseList = mutableListOf<Exercise>()
        val categories = listOf("Push", "Pull", "Leg")
        val assetManager = context.assets

        for (category in categories) {
            try {
                val muscleGroups = assetManager.list("exercises/$category") ?: emptyArray<String>()

                for (muscleGroup in muscleGroups) {
                    // Bỏ qua nếu là file, chỉ đọc các thư mục nhóm cơ
                    if (muscleGroup.endsWith(".gif") || muscleGroup.endsWith(".json")) continue

                    // 1. Thử tìm và đọc file howto.json trong thư mục nhóm cơ
                    val instructionsMap = mutableMapOf<String, List<String>>()
                    try {
                        val jsonString = assetManager.open("exercises/$category/$muscleGroup/howto.json")
                            .bufferedReader().use { it.readText() }

                        // Parse JSON Array
                        val jsonArray = JSONArray(jsonString)
                        for (i in 0 until jsonArray.length()) {
                            val jsonObject = jsonArray.getJSONObject(i)
                            // Lấy chính xác tên file gif từ JSON (lưu ý phân biệt chữ hoa, chữ thường)
                            val gifFile = jsonObject.optString("gif_file")
                            val instructionsJsonArray = jsonObject.optJSONArray("instructions")
                            val instList = mutableListOf<String>()

                            if (instructionsJsonArray != null) {
                                for (j in 0 until instructionsJsonArray.length()) {
                                    instList.add(instructionsJsonArray.getString(j))
                                }
                            }
                            // Ánh xạ tên file GIF với danh sách hướng dẫn
                            instructionsMap[gifFile] = instList
                        }
                    } catch (e: Exception) {
                        // Nếu thư mục này không có file howto.json hoặc file bị lỗi cú pháp, map sẽ rỗng
                    }

                    // 2. Đọc file GIF và ghép nối với hướng dẫn
                    val files = assetManager.list("exercises/$category/$muscleGroup") ?: emptyArray<String>()
                    for (fileName in files) {
                        if (fileName.endsWith(".gif")) {
                            val displayName = fileName.removeSuffix(".gif")
                                .split("_")
                                .joinToString(" ") { word ->
                                    word.replaceFirstChar { it.uppercase() }
                                }
                            val assetPath = "file:///android_asset/exercises/$category/$muscleGroup/$fileName"

                            // Lấy hướng dẫn tương ứng với tên file, nếu không có thì trả về mảng rỗng
                            val instructions = instructionsMap[fileName] ?: emptyList()

                            exerciseList.add(Exercise(displayName, assetPath, category, muscleGroup, instructions))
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