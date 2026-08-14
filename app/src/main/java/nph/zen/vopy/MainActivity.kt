package nph.zen.vopy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import nph.zen.vopy.ui.MainScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Khởi tạo bảng màu tối đen tuyền (AMOLED Black) để tiết kiệm pin và tạo độ sâu UI
        val pureBlackColorScheme = darkColorScheme(
            background = Color.Black,
            surface = Color.Black,
            onBackground = Color.White,
            onSurface = Color.White,
            primary = Color.White
        )

        setContent {
            // Áp dụng bảng màu vừa tạo vào MaterialTheme của ứng dụng
            MaterialTheme(colorScheme = pureBlackColorScheme) {
                MainScreen()
            }
        }
    }
}