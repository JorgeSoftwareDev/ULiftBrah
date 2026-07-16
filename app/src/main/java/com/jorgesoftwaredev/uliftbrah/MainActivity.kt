package com.jorgesoftwaredev.uliftbrah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jorgesoftwaredev.uliftbrah.ui.theme.ULiftBrahTheme
import android.util.Log
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.jorgesoftwaredev.uliftbrah.data.AppDatabase
import com.jorgesoftwaredev.uliftbrah.data.Exercise
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "uliftbrah.db").build()

        lifecycleScope.launch {
            db.exerciseDao().insert(Exercise(name = "Bench Press", muscleGroup = "Chest"))
            db.exerciseDao().getAll().collect { list ->
                Log.d("ULIFT", "Exercises in DB: $list")
            }
        }
        setContent {
            ULiftBrahTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ULiftBrahTheme {
        Greeting("Android")
    }
}