package com.example.lab7.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RobotCleanerScreen(
    modifier: Modifier = Modifier,
    onMenuClick: () -> Unit = {},
    onDetailsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(RobotColors.Page)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.55f)
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF0A6CC7), Color(0xFF0078D4))
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MenuIcon(onClick = onMenuClick)
                    BatteryIcon()
                }

                Spacer(Modifier.height(22.dp))

                Text(
                    text = "Robot Cleaner",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "The bin is empty!",
                    color = RobotColors.BlueLight,
                    fontSize = 13.sp
                )

                Spacer(Modifier.weight(1f))

                RobotIllustration(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .aspectRatio(1f)
                )

                Spacer(Modifier.weight(1f))

                Text(
                    text = "Charging completed",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(24.dp))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.75f)
                .padding(horizontal = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircleIconButton(
                    size = 52.dp,
                    background = Color(0xFFE3EDF7),
                    onClick = onDetailsClick
                ) {
                    ClockIcon()
                }

                CircleIconButton(
                    size = 78.dp,
                    background = Color.White
                ) {
                    PowerIcon()
                }

                CircleIconButton(
                    size = 52.dp,
                    background = Color(0xFFE3EDF7),
                    onClick = onSettingsClick
                ) {
                    CalendarIcon()
                }
            }

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Clean",
                    color = Color(0xFF9AAAB8),
                    fontSize = 12.sp
                )
                Text(
                    text = "Enter device",
                    color = RobotColors.Blue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun RobotCleanerPreview() {
    Lab7Theme(dynamicColor = false) {
        RobotCleanerScreen()
    }
}