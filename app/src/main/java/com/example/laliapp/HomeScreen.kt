package com.example.laliapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.setValue
import androidx.compose.foundation.clickable
import androidx.compose.material3.OutlinedButton

@Composable
fun HomeScreen(
    isListening: Boolean,
    onMicClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Button(
            onClick = { },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 35.dp, end = 20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE67E22)
            ),
            border = BorderStroke(
                2.dp,
                Color(0xFFE67E22)
            ),
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(
                horizontal = 18.dp,
                vertical = 10.dp
            )
        ) {
            Text(
                text = "🎧",
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "सहायता",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "नमस्ते, मैं Lali हूँ",
                color = Color.Gray,
                fontSize = 22.sp
            )
            Spacer(modifier = Modifier.height(50.dp))
            val infiniteTransition = rememberInfiniteTransition(label = "")
            val rotation by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = 5000,
                        easing = LinearEasing
                    )
                ),
                label = ""
            )
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .clickable { onMicClick() },
                contentAlignment = Alignment.Center
            ) {
                if (!isListening) {
                    val infiniteTransition = rememberInfiniteTransition(label = "")
                    val rotation by infiniteTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = 360f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(
                                durationMillis = 5000,
                                easing = LinearEasing
                            )
                        ),
                        label = ""
                    )
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .rotate(rotation)
                    ) {
                        val radius = size.minDimension / 2 - 28f
                        val dashCount = 64
                        repeat(dashCount) { i ->
                            val angle = Math.toRadians(i * (360.0 / dashCount))
                            val x = center.x + radius * cos(angle).toFloat()
                            val y = center.y + radius * sin(angle).toFloat()
                            val dashLength = 12f
                            val dx = (-sin(angle)).toFloat() * dashLength / 2
                            val dy = (cos(angle)).toFloat() * dashLength / 2
                            drawLine(
                                color = Color(0xFF1E4DB7),
                                start = Offset(x - dx, y - dy),
                                end = Offset(x + dx, y + dy),
                                strokeWidth = 5f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                } else {
                    // Solid outer ring (Listening Screen)
                    Box(
                        modifier = Modifier
                            .size(205.dp)
                            .border(
                                width = 4.dp,
                                color = Color(0xFF9CB3E8),
                                shape = CircleShape
                            )
                    )
                }
                // Glow
                Box(
                    modifier = Modifier
                        .size(175.dp)
                        .background(Color(0x154A90FF), CircleShape)
                )
                // Dark Blue Ring
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .border(
                            width = 20.dp,
                            color = Color(0xFF214EA8),
                            shape = CircleShape
                        )
                )
                // Light Blue Ring
                Box(
                    modifier = Modifier
                        .size(82.dp)
                        .border(
                            width = 16.dp,
                            color = Color(0xFF8CC7FF),
                            shape = CircleShape
                        )
                )
                // White Center
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(Color.White, CircleShape)
                )
            }
            Spacer(modifier = Modifier.height(50.dp))
            if (!isListening) {
                Text(
                    text = "कहीं भी टैप करें\nऔर बोलें",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 36.sp,
                    lineHeight = 40.sp
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "\"प्रीति स्टोर से सामान मंगवाओ\"\nजैसे बोल कर बताएं",
                    textAlign = TextAlign.Center,
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            } else {
                Text(
                    text = "मैं सुन रही हूँ..",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 36.sp,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "आराम से बोलिए, जब हो जाए तब फिर टैप करें",
                    textAlign = TextAlign.Center,
                    color = Color.Gray,
                    fontSize = 16.sp,
                    lineHeight = 24.sp
                )
                }
            }
        }
    }
