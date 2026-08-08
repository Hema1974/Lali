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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import android.speech.tts.TextToSpeech

@Composable
fun PreparingScreen(
    onBack: () -> Unit,
    onSpeakFinished: () -> Unit = {}
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {

        lateinit var tts: TextToSpeech

        tts = TextToSpeech(context) { status ->

            if (status == TextToSpeech.SUCCESS) {

                tts.language = java.util.Locale("hi", "IN")

                tts.speak(
                    "अगर आप ऑर्डर की स्थिति जानना चाहते हैं, तो बोलिए, हमारा ऑर्डर कहाँ पर आ गया।",
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "prepare"
                )
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        // ---------------- Top Bar ----------------

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {
                    onBack()
                },
                modifier = Modifier.size(72.dp),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, Color(0xFFE5E5E5)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color(0xFFF6F7FB)
                )
            ) {
                Text(
                    text = "←",
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Button(
                onClick = { },
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(2.dp, Color(0xFFD56C00)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE67E22)
                ),
                contentPadding = PaddingValues(
                    horizontal = 22.dp,
                    vertical = 14.dp
                )
            ) {
                Text(
                    "🎧  सहायता",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(80.dp))

        // ---------------- Success Circle ----------------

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
                    .background(
                        Color(0xFF188038),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✓",
                    color = Color.Black,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // ---------------- Status ----------------

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFF3F5FA),
                    RoundedCornerShape(30.dp)
                )
                .border(
                    1.dp,
                    Color(0xFFD8DDE8),
                    RoundedCornerShape(30.dp)
                )
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🟢  स्वीकार हो गया - तैयार हो रहा है",
                color = Color.DarkGray,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // ---------------- Title ----------------

        Text(
            text = "प्रीति स्टोर आपका सामान\nतैयार कर रही है",
            textAlign = TextAlign.Center,
            fontSize = 36.sp,
            lineHeight = 52.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(45.dp))

        Text(
            text = "अनुमानित समय: 12 मिनट में डिलीवरी",
            fontSize = 22.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}