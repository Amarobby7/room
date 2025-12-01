package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.app.data.PasswordDatabase
import com.example.app.data.PasswordEntity
import com.example.app.ui.FirstTimeScreen
import com.example.app.ui.LoginScreen
import com.example.app.ui.WelcomeScreen
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = PasswordDatabase.getDatabase(this)
        val dao = db.passwordDao()

        setContent {
            var screen by remember { mutableStateOf("loading") }
            val scope = rememberCoroutineScope()

            LaunchedEffect(true) {
                screen = if (Prefs.isFirstTime(this@MainActivity)) "first" else "login"
            }

            when (screen) {
                "first" -> FirstTimeScreen { newPass ->
                    scope.launch {
                        dao.savePassword(PasswordEntity(password = newPass))
                        Prefs.setNotFirstTime(this@MainActivity)
                        screen = "welcome"
                    }
                }
                "login" -> LoginScreen { entered ->
                    scope.launch {
                        val stored = dao.getPassword()
                        if (entered == stored?.password) {
                            screen = "welcome"
                        }
                    }
                }
                "welcome" -> WelcomeScreen {
                    screen = "first"
                }
            }
        }
    }
}
