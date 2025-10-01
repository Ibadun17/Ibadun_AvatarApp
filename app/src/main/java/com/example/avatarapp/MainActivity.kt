package com.example.avatarapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.avatarapp.ui.theme.AvatarAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvatarAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AvatarScreen()
                }
            }
        }
    }
}

@Composable
fun AvatarScreen() {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFE4E1)), // warna latar belakang pink muda seperti contoh
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header (Title Bar)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE91E63)) // warna merah muda cerah
                .padding(vertical = 35.dp),
            contentAlignment = Alignment.CenterStart // ⬅️ pindahkan ke kiri
        ) {
            Text(
                text = "AvatarApp",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(start = 16.dp) // ⬅️ beri jarak dari sisi kiri
            )
        }


        // Avatar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            // Layer dasar: wajah
            Image(
                painter = painterResource(id = R.drawable.face),
                contentDescription = "Face Base",
                modifier = Modifier.size(550.dp)
            )

            // Alis
            if (showBrow) {
                Image(
                    painter = painterResource(id = R.drawable.brow),
                    contentDescription = "Brow",
                    modifier = Modifier
                        .size(269.dp)
                        .offset(y = (-49).dp) // naik ke atas wajah
                )
            }

            // Mata
            if (showEye) {
                Image(
                    painter = painterResource(id = R.drawable.eye),
                    contentDescription = "Eye",
                    modifier = Modifier
                        .size(241.dp)
                        .offset(y = (-10).dp) // sedikit di atas tengah wajah
                )
            }

            // Hidung
            if (showNose) {
                Image(
                    painter = painterResource(id = R.drawable.nose),
                    contentDescription = "Nose",
                    modifier = Modifier
                        .size(77.dp)
                        .offset(y = (38).dp) // agak ke bawah
                )
            }

            // Mulut
            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.mouth),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .size(130.dp)
                        .offset(y = (105).dp) // posisi paling bawah
                )
            }
        }

        // Checkbox bar
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        ) {
            FilterCheckbox("Brow", showBrow) { showBrow = it }
            FilterCheckbox("Eye", showEye) { showEye = it }
            FilterCheckbox("Nose", showNose) { showNose = it }
            FilterCheckbox("Mouth", showMouth) { showMouth = it }
        }
    }
}

@Composable
fun FilterCheckbox(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Text(text, fontSize = 14.sp)
    }
}
