package com.sudarkov.pz3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sudarkov.pz3.ui.theme.SportTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SportTheme { RepositoryPracticeScreen() } }
    }
}

@Composable
fun RepositoryPracticeScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Git • Android Studio", fontSize = 28.sp, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text("Практическая работа №3", style = MaterialTheme.typography.titleLarge)
        Text("Локальный репозиторий, коммиты и ветки Session1 / Session2 / Session3")
        Spacer(Modifier.height(20.dp))
        Button(onClick = { }) { Text("Проект готов к работе с Git") }
    }
}
