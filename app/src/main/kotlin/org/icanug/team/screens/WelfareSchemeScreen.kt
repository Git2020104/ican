package org.icanug.team.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.BusinessCenter
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.MonetizationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.icanug.team.components.DarkText
import org.icanug.team.components.PrimaryOrange
import org.icanug.team.components.WhiteText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelfareSchemeScreen(
    onBackClick: () -> Unit = {}
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Investments", "Welfare Scheme", "Enterprise Hub")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Enterprise & Welfare",
                        fontWeight = FontWeight.Bold,
                        color = WhiteText
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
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
                .background(Color(0xFFF8F9FA))
        ) {
            PrimaryTabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = Color.White,
                contentColor = PrimaryOrange
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                when (selectedTabIndex) {
                    0 -> JointInvestmentsTab()
                    1 -> WelfareSchemeTab()
                    2 -> EnterpriseHubTab()
                }
            }
        }
    }
}

// ==========================================
// 1. JOINT INVESTMENTS TAB
// ==========================================
@Composable
private fun JointInvestmentsTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Summary Balance Card
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryOrange),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Total Cooperative Holdings",
                    fontSize = 13.sp,
                    color = WhiteText.copy(alpha = 0.8f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "UGX 1,250,000",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = WhiteText
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(text = "Monthly Savings", fontSize = 11.sp, color = WhiteText.copy(alpha = 0.8f))
                        Text(text = "UGX 50,000 / mo", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhiteText)
                    }
                    Column {
                        Text(text = "Profit Share Pool", fontSize = 11.sp, color = WhiteText.copy(alpha = 0.8f))
                        Text(text = "UGX 120,000", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = WhiteText)
                    }
                }
            }
        }

        Text(text = "Active Joint Ventures", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)

        // Project Card 1
        VentureProgressCard(
            title = "AICAN Agri-Business Venture",
            category = "Cooperative Enterprise",
            raisedAmount = "UGX 15,000,000",
            targetAmount = "UGX 20,000,000",
            progress = 0.75f
        )

        // Project Card 2
        VentureProgressCard(
            title = "Youth Skills & Tech Hub",
            category = "Training & Services",
            raisedAmount = "UGX 4,200,000",
            targetAmount = "UGX 10,000,000",
            progress = 0.42f
        )
    }
}

// ==========================================
// 2. WELFARE SCHEME TAB
// ==========================================
@Composable
private fun WelfareSchemeTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Status Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(PrimaryOrange.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Shield,
                        contentDescription = null,
                        tint = PrimaryOrange
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Life-Time Memories Scheme",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                    Text(
                        text = "Status: Active Member",
                        fontSize = 12.sp,
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Nominated Beneficiaries",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
            Text(
                text = "(Parent, Spouse, Child Order)",
                fontSize = 11.sp,
                color = Color.Gray
            )
        }

        // Beneficiary Cards List
        BeneficiaryTile(
            name = "Mary Mukasa",
            relationship = "Parent (Mother)",
            age = "58 yrs",
            address = "Mbarara, Uganda"
        )

        BeneficiaryTile(
            name = "David Mukasa",
            relationship = "Spouse",
            age = "29 yrs",
            address = "Kampala, Uganda"
        )

        Button(
            onClick = { /* Open Add Beneficiary Form */ },
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(imageVector = Icons.Outlined.Add, contentDescription = null, tint = WhiteText)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Add / Update Beneficiary", color = WhiteText, fontWeight = FontWeight.Bold)
        }
    }
}

// ==========================================
// 3. ENTERPRISE HUB TAB
// ==========================================
@Composable
private fun EnterpriseHubTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Member Business Directory",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        MemberBusinessCard(
            businessName = "Anchored IT Solutions",
            owner = "Alex Tumusiime",
            type = "Sole Proprietorship",
            category = "ICT & Tech Support"
        )

        MemberBusinessCard(
            businessName = "Graceful Apparel & Designs",
            owner = "Sarah Katuramu",
            type = "Partnership",
            category = "Fashion & Tailoring"
        )
    }
}

// ==========================================
// REUSABLE COMPONENTS
// ==========================================
@Composable
private fun VentureProgressCard(
    title: String,
    category: String,
    raisedAmount: String,
    targetAmount: String,
    progress: Float
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
            Text(text = category, fontSize = 12.sp, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = PrimaryOrange,
                trackColor = PrimaryOrange.copy(alpha = 0.2f),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Raised: $raisedAmount", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = DarkText)
                Text(text = "Goal: $targetAmount", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
private fun BeneficiaryTile(
    name: String,
    relationship: String,
    age: String,
    address: String
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.FamilyRestroom,
                contentDescription = null,
                tint = PrimaryOrange,
                modifier = Modifier.size(28.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
                Text(text = "$relationship • $age", fontSize = 12.sp, color = Color.Gray)
                Text(text = address, fontSize = 11.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
private fun MemberBusinessCard(
    businessName: String,
    owner: String,
    type: String,
    category: String
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.BusinessCenter,
                    contentDescription = null,
                    tint = PrimaryOrange,
                    modifier = Modifier.size(20.dp)
                )
                Text(text = businessName, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DarkText)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Category: $category", fontSize = 12.sp, color = DarkText)
            Text(text = "Owner: $owner ($type)", fontSize = 12.sp, color = Color.Gray)
        }
    }
}