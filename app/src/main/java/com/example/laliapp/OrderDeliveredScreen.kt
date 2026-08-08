package com.example.laliapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FeedbackScreen(
    onBack: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.size(72.dp),
                border = BorderStroke(1.dp, Color(0xFFE6E6E6)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color(0xFFF5F6FA)
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "←",
                    fontSize = 34.sp,
                    color = Color.Black
                )
            }

            Button(
                onClick = {},
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(2.dp, Color(0xFFD36B00)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE88A25)
                ),
                contentPadding = PaddingValues(
                    horizontal = 22.dp,
                    vertical = 14.dp
                )
            ) {
                Text(
                    text = "🎧  सहायता",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(65.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            Box(
                modifier = Modifier
                    .size(210.dp)
                    .border(
                        3.dp,
                        Color(0xFFB9C8F6),
                        CircleShape
                    )
            )

            Box(
                modifier = Modifier
                    .size(125.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF188038)),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "❤",
                    color = Color.Black,
                    fontSize = 42.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "धन्यवाद!",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "क्या मैंने आपकी सही मदद की?",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}