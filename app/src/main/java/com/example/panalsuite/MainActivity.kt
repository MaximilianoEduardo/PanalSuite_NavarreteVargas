package com.example.panalsuite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.panalsuite.data.AppDatabase
import com.example.panalsuite.data.repository.AuthRepositoryImpl
import com.example.panalsuite.data.TicketRepositoryImpl
import com.example.panalsuite.ui.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicializar la base de datos y repositorios
        val database = AppDatabase.getDatabase(applicationContext)
        val ticketRepository = TicketRepositoryImpl(database.ticketDao())
        val authRepository = AuthRepositoryImpl()

        setContent {
            MaterialTheme {
                Surface {
                    // 2. Crear el controlador de navegación
                    val navController = rememberNavController()

                    // 3. Pasar los 3 parámetros requeridos
                    AppNavigation(
                        navController = navController,
                        ticketRepository = ticketRepository,
                        authRepository = authRepository
                    )
                }
            }
        }
    }
}