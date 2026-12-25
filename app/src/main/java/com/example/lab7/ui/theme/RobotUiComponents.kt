package com.example.lab7.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab7.R

internal object RobotColors {
    val Blue = Color(0xFF0B72D0)
    val BlueDark = Color(0xFF075DA8)
    val BlueLight = Color(0xFFA8D4F5)
    val Panel = Color(0xFFEAF2FB)
    val Page = Color(0xFFF4F8FC)
    val Muted = Color(0xFF8FA7B8)
    val Navy = Color(0xFF0B2B3D)
    val NavyCard = Color(0xFF123D50)
    val NavyMuted = Color(0xFFA9C7DA)
}

@Composable
internal fun MenuIcon(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val clickModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }

    Image(
        painter = painterResource(R.drawable.ic_menu),
        contentDescription = if (onClick != null) "Open menu" else null,
        contentScale = ContentScale.Fit,
        modifier = modifier.then(clickModifier).size(24.dp)
    )
}

@Composable
internal fun BatteryIcon(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_battery),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier.size(28.dp)
    )
}

@Composable
internal fun PowerIcon(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_power),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier.size(30.dp)
    )
}

@Composable
internal fun ClockIcon(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_clock),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier.size(26.dp)
    )
}

@Composable
internal fun CalendarIcon(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_calendar),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier.size(26.dp)
    )
}

@Composable
internal fun CircleIconButton(
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    background: Color = Color.White,
    onClick: () -> Unit = {},
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
internal fun RobotSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(44.dp)
            .height(24.dp)
            .clip(CircleShape)
            .background(if (checked) RobotColors.Blue else Color(0xFFCBD8E4))
            .clickable { onCheckedChange(!checked) },
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .padding(2.dp)
                .size(20.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Image(
                    painter = painterResource(R.drawable.ic_check),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
internal fun SettingRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    showChevron: Boolean = true,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(RobotColors.Panel)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = RobotColors.Muted,
            fontSize = 13.sp,
            lineHeight = 15.sp,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = value,
            color = RobotColors.Blue,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )

        if (showChevron) {
            Spacer(Modifier.width(6.dp))
            Image(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
internal fun SettingToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    accent: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(RobotColors.Panel),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (accent) {
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .fillMaxHeight()
                    .background(RobotColors.Blue)
            )
        }

        Text(
            text = label,
            color = RobotColors.Navy,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .padding(start = if (accent) 13.dp else 16.dp)
                .weight(1f)
        )

        RobotSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )

        Spacer(Modifier.width(8.dp))
    }
}

@Composable
internal fun RobotIllustration(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_robot_vacuum),
        contentDescription = "Robot cleaner",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}

@Composable
internal fun FloorMap(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_floor_map),
        contentDescription = "Cleaning map",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}

@Composable
internal fun StatItem(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = label,
            color = RobotColors.NavyMuted,
            fontSize = 11.sp,
            lineHeight = 14.sp
        )
    }
}