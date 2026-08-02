package org.icanug.team.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.icanug.team.components.DarkText
import org.icanug.team.components.PrimaryOrange
import org.icanug.team.components.WhiteText

// Supplementary Colors
val AccentGreen = Color(0xFF2E7D32)
val AccentBlue = Color(0xFF1976D2)
val AccentPurple = Color(0xFF7B1FA2)
val CardBackground = Color(0xFFF8F9FA)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(
    onBackClick: () -> Unit = {},
    onExportPdfClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Financial Reports",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = WhiteText
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = WhiteText
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onExportPdfClick) {
                        Icon(
                            imageVector = Icons.Outlined.FileDownload,
                            contentDescription = "Export PDF Report",
                            tint = WhiteText
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryOrange)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF4F5F7))
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // 1. Hero Total Savings & Equity Card
            HeroBalanceCard()

            // 2. Financial Metrics Overview Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricCard(
                    title = "Monthly Target",
                    value = "UGX 250,000",
                    subtext = "80% Achieved",
                    icon = Icons.Outlined.TrendingUp,
                    iconTint = AccentGreen,
                    modifier = Modifier.weight(1f)
                )
                MetricCard(
                    title = "Security Fund",
                    value = "UGX 450,000",
                    subtext = "Emergency Reserve",
                    icon = Icons.Outlined.Shield,
                    iconTint = AccentPurple,
                    modifier = Modifier.weight(1f)
                )
            }

            // 3. Monthly Contribution Visual Bar Chart
            MonthlyTrendCard()

            // 4. Portfolio / Fund Asset Allocation Breakdown
            AssetAllocationCard()

            // 5. Recent Financial Activity / Statement Summary
            RecentActivityCard()

            // 6. Download / Share Report Action
            OutlinedButton(
                onClick = onExportPdfClick,
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, PrimaryOrange),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.FileDownload,
                    contentDescription = null,
                    tint = PrimaryOrange
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "DOWNLOAD FULL PDF STATEMENT",
                    fontWeight = FontWeight.Bold,
                    color = PrimaryOrange
                )
            }
        }
    }
}

@Composable
fun HeroBalanceCard() {
    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(PrimaryOrange, Color(0xFFC76D00))
                    )
                )
                .padding(24.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TOTAL SAVINGS BALANCE",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = WhiteText.copy(alpha = 0.85f),
                        letterSpacing = 1.sp
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(WhiteText.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "FY 2026",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WhiteText
                        )
                    }
                }

                Text(
                    text = "UGX 3,420,000",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = WhiteText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Dividends Earned", fontSize = 11.sp, color = WhiteText.copy(alpha = 0.75f))
                        Text("UGX 185,000", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhiteText)
                    }
                    Column {
                        Text("Active Loan", fontSize = 11.sp, color = WhiteText.copy(alpha = 0.75f))
                        Text("UGX 0.00", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhiteText)
                    }
                }
            }
        }
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    subtext: String,
    icon: ImageVector,
    iconTint: Color,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(iconTint.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
            }

            Text(text = title, fontSize = 12.sp, color = DarkText.copy(alpha = 0.6f))
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Text(text = subtext, fontSize = 10.sp, color = iconTint, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun MonthlyTrendCard() {
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
    // Bar heights represented in percentages (0.0f to 1.0f)
    val values = listOf(0.45f, 0.60f, 0.50f, 0.85f, 0.70f, 1.00f)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Contribution History",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                    Text(
                        text = "Last 6 Months (in UGX '000)",
                        fontSize = 12.sp,
                        color = DarkText.copy(alpha = 0.6f)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AccentGreen.copy(alpha = 0.12f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "+14.2% Growth",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = AccentGreen
                    )
                }
            }

            // Bar Chart Representation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                months.forEachIndexed { index, month ->
                    val heightRatio = values[index]

                    var animatedRatio by remember { mutableStateOf(0f) }
                    val animatedHeight by animateFloatAsState(
                        targetValue = animatedRatio,
                        animationSpec = tween(durationMillis = 800, delayMillis = index * 100),
                        label = "BarAnimation"
                    )

                    LaunchedEffect(Unit) {
                        animatedRatio = heightRatio
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(22.dp)
                                .height((100 * animatedHeight).dp)
                                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                .background(
                                    if (index == months.lastIndex) PrimaryOrange else PrimaryOrange.copy(alpha = 0.4f)
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = month,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = DarkText.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AssetAllocationCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Fund Asset Distribution",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            AllocationRow(
                label = "Regular Savings Account",
                percentage = "65%",
                amount = "UGX 2,223,000",
                progress = 0.65f,
                color = PrimaryOrange
            )
            AllocationRow(
                label = "Emergency Security Fund",
                percentage = "25%",
                amount = "UGX 855,000",
                progress = 0.25f,
                color = AccentBlue
            )
            AllocationRow(
                label = "Association Shares & Investment",
                percentage = "10%",
                amount = "UGX 342,000",
                progress = 0.10f,
                color = AccentPurple
            )
        }
    }
}

@Composable
fun AllocationRow(
    label: String,
    percentage: String,
    amount: String,
    progress: Float,
    color: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 13.sp, color = DarkText, fontWeight = FontWeight.Medium)
            Text(text = "$amount ($percentage)", fontSize = 12.sp, color = DarkText.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
        }
        LinearProgressIndicator(
            progress = { progress },
            color = color,
            trackColor = color.copy(alpha = 0.15f),
            strokeCap = StrokeCap.Round,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )
    }
}

@Composable
fun RecentActivityCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Transactions",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
                Text(
                    text = "View All",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryOrange
                )
            }

            TransactionItem(
                title = "Monthly Contribution",
                date = "Jul 28, 2026",
                amount = "+ UGX 250,000",
                isCredit = true
            )
            TransactionItem(
                title = "Emergency Fund Top-up",
                date = "Jul 15, 2026",
                amount = "+ UGX 50,000",
                isCredit = true
            )
            TransactionItem(
                title = "Welfare Relief Contribution",
                date = "Jun 30, 2026",
                amount = "- UGX 20,000",
                isCredit = false
            )
        }
    }
}

@Composable
fun TransactionItem(
    title: String,
    date: String,
    amount: String,
    isCredit: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(if (isCredit) AccentGreen.copy(alpha = 0.12f) else Color.Red.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCredit) Icons.Outlined.ArrowDownward else Icons.Outlined.ArrowUpward,
                    contentDescription = null,
                    tint = if (isCredit) AccentGreen else Color.Red,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                Text(text = date, fontSize = 11.sp, color = DarkText.copy(alpha = 0.5f))
            }
        }
        Text(
            text = amount,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = if (isCredit) AccentGreen else Color.DarkGray
        )
    }
}