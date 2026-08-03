package org.icanug.team.components

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.FolderSpecial
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar
import org.icanug.team.R

val PrimaryOrange = Color(0xFFE58000)
val DarkText = Color(0xFF2C2C2C)
val WhiteText = Color(0xFFFFFFFF)

private fun getGreeting(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 5..11 -> "Good Morning"
        in 12..16 -> "Good Afternoon"
        in 17..21 -> "Good Evening"
        else -> "Good Night"
    }
}

@Composable
fun SetSystemBarsColor(color: Color) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = color.toArgb()
            window.navigationBarColor = color.toArgb()
        }
    }
}

@Composable
fun TopPane(
    onLoginClick: () -> Unit = {},
    onNavigateToBibleStudy: () -> Unit = {},
    onNavigateToFellowships: () -> Unit = {},
    onNavigateToReports: () -> Unit = {},
    onNavigateToResources: () -> Unit = {},
    onNavigateToProjects: () -> Unit = {},
    onNavigateToGallery: () -> Unit = {}
) {
    SetSystemBarsColor(color = PrimaryOrange)

    val greeting = remember { getGreeting() }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.you_mirrior),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .alpha(0.82f)
                .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = greeting,
                textAlign = TextAlign.Start,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = WhiteText
            )

            // Compact Login Card
            Card(
                shape = RoundedCornerShape(4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Welcome To",
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp,
                        color = DarkText.copy(alpha = 0.7f)
                    )

                    Text(
                        text = "iCAN Official App",
                        textAlign = TextAlign.Center,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Button(
                        onClick = onLoginClick,
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(
                            text = "LOG IN",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = WhiteText
                        )
                    }
                }
            }

            // Quick Action Grid Cards (3x2 Layout)
            Column(
                modifier = Modifier.fillMaxWidth() .padding(horizontal = 30.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Row 1 (Bible Study, Fellowships, Reports)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CompactGridCard(
                        title = "Bible Study",
                        icon = Icons.Outlined.AutoStories,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToBibleStudy
                    )
                    CompactGridCard(
                        title = "Fellowships",
                        icon = Icons.Outlined.Groups,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToFellowships
                    )
                    CompactGridCard(
                        title = "Reports",
                        icon = Icons.Outlined.BarChart,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToReports
                    )
                }

                // Row 2 (Resources, Projects, Gallery)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CompactGridCard(
                        title = "Resources",
                        icon = Icons.Outlined.FolderSpecial,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToResources
                    )
                    CompactGridCard(
                        title = "Projects",
                        icon = Icons.Outlined.AccountTree,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToProjects
                    )
                    CompactGridCard(
                        title = "Gallery",
                        icon = Icons.Outlined.Collections,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToGallery
                    )
                }
            }
        }
    }
}

@Composable
fun CompactGridCard(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(width = 1.dp, color = WhiteText.copy(alpha = 0.25f)),
        modifier = modifier.height(85.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = WhiteText,
                    modifier = Modifier.size(34.dp)
                )
            }

            Surface(
                color = Color.White,
                shape = RoundedCornerShape(bottomStart = 4.dp, bottomEnd = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp, horizontal = 3.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = title,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}