package com.example.laliapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ConfirmScreen(
    spokenText: String
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        //================ TOP BAR ===================

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedButton(
                onClick = { },
                modifier = Modifier.size(60.dp),
                border = BorderStroke(1.dp, Color(0xFFE8E8E8)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color(0xFFF7F7FB)
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    "←",
                    fontSize = 26.sp,
                    color = Color.Black
                )
            }

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE88A25)
                ),
                border = BorderStroke(2.dp, Color(0xFFD36B00)),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "🎧  सहायता",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "🔊 अभी बोला जा रहा है",
            color = Color.Gray,
            fontSize = 22.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "मैंने यह समझा:",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "\"$spokenText\"",
            textAlign = TextAlign.Center,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 42.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        //================ CARD ===================

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFF4F6FB),
                    RoundedCornerShape(24.dp)
                )
                .border(
                    1.dp,
                    Color(0xFFD9DEE8),
                    RoundedCornerShape(24.dp)
                )
                .padding(horizontal = 18.dp, vertical = 20.dp)
        ) {
            InfoRow("दुकान", "प्रीति स्टोर")
            DividerLine()
            InfoRow("सामान", "2 आटा · 1 चीनी")
            DividerLine()
            InfoRow("डिलिवरी", "12 मिनट")
            DividerLine()
            InfoRow("कीमत", "₹231", Color(0xFF2F9E5B))
        }
    }
}

@Composable
fun DividerLine() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 14.dp),
        color = Color(0xFFD7DCE8)
    )
}

@Composable
fun InfoRow(
    left: String,
    right: String,
    rightColor: Color = Color.DarkGray
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = left,
            fontSize = 21.sp,
            color = Color.Gray
        )

        Text(
            text = right,
            fontSize = 21.sp,
            color = rightColor,
            fontWeight = FontWeight.Bold
        )
    }
}