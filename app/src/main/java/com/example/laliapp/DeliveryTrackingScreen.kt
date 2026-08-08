package com.example.laliapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun DeliveryStatusScreen(
    onBack: () -> Unit,
    onFinished: () -> Unit
) {

    LaunchedEffect(Unit) {
        delay(7000)
        onFinished()
    }

    val calendar = remember { Calendar.getInstance() }
    val formatter = remember { SimpleDateFormat("hh:mm a", Locale.getDefault()) }

    val acceptedTime = formatter.format(calendar.time)

    calendar.add(Calendar.MINUTE, 3)
    val checkedTime = formatter.format(calendar.time)

    calendar.add(Calendar.MINUTE, 6)
    val deliveredTime = formatter.format(calendar.time)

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
                onClick = { onBack() },
                modifier = Modifier.size(60.dp),
                border = BorderStroke(1.dp, Color(0xFFE8E8E8)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color(0xFFF7F7FB)
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "←",
                    fontSize = 26.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "आपका ऑर्डर डिलिवर हो गया",
            color = Color.Gray,
            fontSize = 22.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(45.dp))

        StatusItem(
            title = "स्वीकार हो गया",
            time = acceptedTime,
            showLine = true
        )

        StatusItem(
            title = "चेक हो गया",
            time = checkedTime,
            showLine = true
        )

        StatusItem(
            title = "डिलिवर हो गया",
            time = "$deliveredTime  दरवाजे पर रखा गया",
            showLine = false
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun StatusItem(
    title: String,
    time: String,
    showLine: Boolean
) {

    Row(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF149647)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✓",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (showLine) {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height(60.dp)
                        .background(Color(0xFF149647))
                )
            }
        }

        Spacer(modifier = Modifier.width(18.dp))

        Column {

            Text(
                text = title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = time,
                fontSize = 22.sp,
                color = Color.Gray
            )
        }
    }

    Spacer(modifier = Modifier.height(12.dp))
}