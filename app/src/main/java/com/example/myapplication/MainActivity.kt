package com.example.myapplication

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.myapplication.ui.auth.LoginScreen
import com.example.myapplication.ui.navigation.AppNavigation
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                val context = LocalContext.current
                val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                val savedPassword = prefs.getString("user_password", null)

                var isAuthenticated by remember { mutableStateOf(false) }
                var loginError by remember { mutableStateOf(false) }

                if (!isAuthenticated) {
                    LoginScreen(
                        isSettingPassword = savedPassword == null,
                        isError = loginError,
                        onLoginSuccess = { inputPass ->
                            if (savedPassword == null) {
                                // Первый запуск: сохраняем пароль
                                prefs.edit().putString("user_password", inputPass).apply()
                                isAuthenticated = true
                            } else {
                                // Проверка
                                if (inputPass == savedPassword) {
                                    isAuthenticated = true
                                    loginError = false
                                } else {
                                    loginError = true
                                }
                            }
                        }
                    )
                } else {
                    AppNavigation(
                        onLogout = { isAuthenticated = false } // Кнопка выхода
                    )
                }
            }
        }
    }
}