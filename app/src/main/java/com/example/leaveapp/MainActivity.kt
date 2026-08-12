package com.example.leaveapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.leaveapp.navigation.AppNav
import com.example.leaveapp.ui.theme.LeaveAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LeaveAppTheme { AppNav() } }
    }
}
