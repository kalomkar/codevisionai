package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        SleekInterfaceLayout()
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SleekInterfaceLayout() {
  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.size(32.dp).background(Brush.linearGradient(listOf(Color(0xFF06B6D4), Color(0xFF2563EB))), RoundedCornerShape(8.dp)))
            Text("CodeVision AI", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground.copy(alpha = 0.8f))
      )
    },
    bottomBar = {
      NavigationBar(containerColor = DarkBackground) {
        NavigationBarItem(selected = true, onClick = {}, icon = { Text("Home", color = PrimaryCyan, fontSize = 10.sp) })
        NavigationBarItem(selected = false, onClick = {}, icon = { Text("His", color = SlateMuted, fontSize = 10.sp) })
      }
    }
  ) { innerPadding ->
    Column(modifier = Modifier.fillMaxSize().padding(innerPadding).background(DarkBackground).padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = EditorBackground), modifier = Modifier.weight(1f).fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("merge_sort.py", color = SlateMuted, fontSize = 10.sp)
        }
      }
      Row(modifier = Modifier.height(100.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = SurfaceBackground), modifier = Modifier.weight(1f)) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Time Complexity", color = SlateMuted, fontSize = 10.sp)
                Text("O(n log n)", color = PrimaryCyan, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
      }
    }
  }
}
