package com.example.myapplication

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Perform root check
                    val isRooted = checkRootMethod()
                    
                    RootCheckScreen(
                        isRooted = isRooted,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }

    /**
     * Common root detection methods as described in Step 3 of the Lab.
     */
    private fun checkRootMethod(): Boolean {
        // Method 1: Check for common root-related files and binaries
        val paths = arrayOf(
            "/system/app/Superuser.apk",
            "/sbin/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/data/local/xbin/su",
            "/data/local/bin/su",
            "/system/sd/xbin/su",
            "/system/bin/failsafe/su",
            "/data/local/su"
        )
        for (path in paths) {
            if (File(path).exists()) return true
        }

        // Method 2: Check Build Tags for "test-keys"
        val buildTags = Build.TAGS
        if ((buildTags != null) && buildTags.contains("test-keys")) return true

        // Method 3: Try to execute 'su' command
        return try {
            Runtime.getRuntime().exec("su")
            true
        } catch (_: Exception) {
            false
        }
    }
}

@Composable
fun RootCheckScreen(isRooted: Boolean, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(24.dp)) {
        Text(
            text = "LAB 12: Root Detection",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "Status:",
            fontSize = 18.sp
        )
        
        Text(
            text = if (isRooted) "ROOT DETECTED" else "DEVICE NOT ROOTED",
            color = if (isRooted) Color.Red else Color.Green,
            fontSize = 28.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
        
        Text(
            text = if (isRooted) 
                "The app has detected that this device is rooted. Access restricted." 
                else "No root signatures found. Access granted.",
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RootCheckPreview() {
    MyApplicationTheme {
        RootCheckScreen(isRooted = false)
    }
}
