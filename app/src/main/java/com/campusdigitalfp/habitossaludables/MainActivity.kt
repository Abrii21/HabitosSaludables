package com.campusdigitalfp.habitossaludables

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.campusdigitalfp.habitossaludables.navigation.Navigation
import com.campusdigitalfp.habitossaludables.ui.theme.HabitosSaludablesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitosSaludablesTheme {
                Navigation()
            }
        }
    }
}