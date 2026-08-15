package nph.zen.vopy.models

// Lớp dữ liệu đại diện cho một bài tập
// Chỉ lưu các thuộc tính cơ bản để tách biệt với logic giao diện
data class Exercise(
    val name: String, 
    val assetPath: String, 
    val category: String,
    val muscleGroup: String,
    val instructions: List<String> = emptyList()
)