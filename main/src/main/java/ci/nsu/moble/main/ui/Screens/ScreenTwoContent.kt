package ci.nsu.moble.main.ui.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ci.nsu.moble.main.ui.theme.PracticeTheme

@Composable
fun ScreenTwoContent(receivedText: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Экран 2 - Полученные данные")

        Spacer(modifier = Modifier.height(16.dp))

        if (receivedText.isEmpty()) {
            Text("Текст пустой. Введите текст на Экране 1 и нажмите 'Отправить на Экран 2'")
        } else {
            Text("Текст с Экрана 1:")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = receivedText,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenTwoContentPreview() {
    PracticeTheme {
        ScreenTwoContent(receivedText = "Пример текста")
    }
}