package com.example.lab7.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab7.R

data class PageModel(
    val name: String,
    val description: String,
    val image: Int,
    val route: String
)

@Composable
fun NavigationMenuScreen(
    pages: List<PageModel>,
    onPageClick: (PageModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(RobotColors.Page)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 20.dp, bottom = 12.dp)
        ) {
            Text(
                text = "Robot Cleaner",
                color = RobotColors.Navy,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.size(4.dp))
            Text(
                text = "Choose a screen",
                color = RobotColors.Muted,
                fontSize = 14.sp
            )
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(
                items = pages,
                key = { it.route }
            ) { model ->
                PageListRow(
                    model = model,
                    onClick = { onPageClick(model) }
                )
            }
        }
    }
}

@Composable
fun PageListRow(
    model: PageModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = RobotColors.Navy)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(RobotColors.NavyCard),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = model.image),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = model.name,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.size(4.dp))
                Text(
                    text = model.description,
                    color = RobotColors.NavyMuted,
                    fontSize = 13.sp,
                    lineHeight = 17.sp
                )
            }

            Spacer(Modifier.width(8.dp))

            Image(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = "Open ${model.name}",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun NavigationMenuPreview() {
    Lab7Theme(dynamicColor = false) {
        NavigationMenuScreen(
            pages = listOf(
                PageModel(
                    name = "Robot Cleaner",
                    description = "Main control and device status",
                    image = R.drawable.ic_robot_vacuum,
                    route = AppRoutes.ROBOT_CLEANER
                ),
                PageModel(
                    name = "Cleaning Details",
                    description = "Cleaning map, time and area",
                    image = R.drawable.ic_floor_map,
                    route = AppRoutes.CLEANING_DETAILS
                ),
                PageModel(
                    name = "Settings",
                    description = "Schedule and cleaning options",
                    image = R.drawable.ic_settings,
                    route = AppRoutes.SETTINGS
                )
            ),
            onPageClick = {}
        )
    }
}
