package org.icanug.team.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun HandbookScreen(
    onBackClick: () -> Unit = {}
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Standards", "Membership", "Governance")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "AICAN Handbook",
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
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryOrange
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF8F9FA))
        ) {
            // Tab Navigation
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

            // Tab Content Body
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                when (selectedTabIndex) {
                    0 -> OverviewTabContent()
                    1 -> StandardsTabContent()
                    2 -> MembershipTabContent()
                    3 -> GovernanceTabContent()
                }
            }
        }
    }
}

// ==========================================
// 1. OVERVIEW TAB
// ==========================================
@Composable
private fun OverviewTabContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Motto Banner
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryOrange.copy(alpha = 0.1f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "MOTTO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryOrange
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "\"Faith in Action, Enterprise with Purpose\"",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            }
        }

        // Vision Card
        HandbookExpandableCard(
            title = "Vision Statement",
            icon = Icons.Outlined.Info,
            defaultExpanded = true
        ) {
            Text(
                text = "To be a Christ-centered network where Seventh-day Adventist youth are empowered to lead, innovate, and serve — building enterprises that sustain lives and strengthen communities.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        // Mission Card
        HandbookExpandableCard(
            title = "Mission Statement",
            icon = Icons.Outlined.MenuBook,
            defaultExpanded = true
        ) {
            Text(
                text = "To disciple and mobilize youth through faith-driven entrepreneurship, cooperative ventures, and community service, creating a legacy of impact anchored in Christ.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        // Core Goals
        HandbookExpandableCard(
            title = "Core Goals",
            icon = Icons.Outlined.CheckCircle
        ) {
            BulletPointItem("Business Ventures", "Establish joint enterprises that generate income and long-term sustainability.")
            BulletPointItem("Employment Opportunities", "Provide jobs for members and wider church communities.")
            BulletPointItem("Unity and Fellowship", "Strengthen bonds among youth through collaboration and shared vision.")
            BulletPointItem("Faith Development", "Encourage spiritual growth alongside economic empowerment.")
            BulletPointItem("Community Impact", "Extend benefits beyond the church, serving society with integrity and compassion.")
        }

        // Core Values
        HandbookExpandableCard(
            title = "Core Values",
            icon = Icons.Outlined.Shield
        ) {
            BulletPointItem("Faith-Centered Living", "Every initiative rooted in Christian principles.")
            BulletPointItem("Integrity & Transparency", "Honesty and transparency in all dealings.")
            BulletPointItem("Unity & Collaboration", "Working together across skills and backgrounds.")
            BulletPointItem("Innovation & Creativity", "Pioneering sustainable business models.")
            BulletPointItem("Service & Compassion", "Commitment to uplifting others and giving back.")
        }
    }
}

// ==========================================
// 2. STANDARDS & PRACTICES TAB
// ==========================================
@Composable
private fun StandardsTabContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HandbookExpandableCard(
            title = "Devotional Lifestyle",
            icon = Icons.Outlined.MenuBook,
            defaultExpanded = true
        ) {
            Text(
                text = "Each member is encouraged to maintain a regular time of personal prayer and Bible study to cultivate continuous spiritual vitality.",
                fontSize = 14.sp,
                color = DarkText
            )
        }

        HandbookExpandableCard(
            title = "Sabbath Observance",
            icon = Icons.Outlined.Info
        ) {
            Text(
                text = "The Sabbath hours from sundown Friday to sundown Saturday are a sacred and joyous time for spiritual renewal, public worship, and Christian fellowship. Shopping, business transactions, and distracting amusements are strictly avoided during this holy time.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        HandbookExpandableCard(
            title = "Modesty & Grooming Guidelines",
            icon = Icons.Outlined.Shield
        ) {
            Text(
                text = "During all association meetings and gatherings, dress and grooming should be modest, neat, and clean:\n\n" +
                        "• Refrain from wearing shorts, jeans, sleeveless tops, skin-tight apparel, or low-cut shirts.\n" +
                        "• Dresses and skirts must be knee-length or below.\n" +
                        "• Jewelry, including wedding rings/bands, is not to be worn.\n" +
                        "• Hair should be kept close to its natural color without flamboyant dyes.\n" +
                        "• Tattoos should be covered whenever possible.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        HandbookExpandableCard(
            title = "Forbidden Items",
            icon = Icons.Outlined.Gavel
        ) {
            Text(
                text = "None shall be found in possession of firearms, hunting/pocket knives, recreational drugs, tobacco, alcoholic beverages, pornography, gang symbols, or occult items. Discovery of such items will call for immediate disciplinary action.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        HandbookExpandableCard(
            title = "Attendance & Punctuality Standards",
            icon = Icons.Outlined.Groups
        ) {
            Text(
                text = "Attendance at scheduled meetings and weekly fellowships is mandatory unless communicated in advance.\n\n" +
                        "• 6 unexcused absences from weekly fellowships result in disciplinary action.\n" +
                        "• 3 unexcused instances of tardiness equal 1 unexcused absence.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }
    }
}

// ==========================================
// 3. MEMBERSHIP TAB
// ==========================================
@Composable
private fun MembershipTabContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HandbookExpandableCard(
            title = "Eligibility Criteria",
            icon = Icons.Outlined.Groups,
            defaultExpanded = true
        ) {
            BulletPointItem("SDA Baptized Members", "Open to all baptized members of the Seventh-day Adventist church aged 12 years and above.")
            BulletPointItem("Community Members", "Open to community members willing to live in harmony with biblical teachings and SDA guidelines.")
            BulletPointItem("Parental Consent", "Applicants under 18 years must obtain parental consent before full admission.")
        }

        HandbookExpandableCard(
            title = "Rights of Members",
            icon = Icons.Outlined.Balance
        ) {
            BulletPointItem("Participation", "Right to associate in all official association activities.")
            BulletPointItem("Voting Power", "Right to vote in General Assembly meetings.")
            BulletPointItem("Economic Access", "Right to benefit from joint business ventures and training programs.")
            BulletPointItem("Fellowship Support", "Right to spiritual support, mentorship, and fellowship.")
        }

        HandbookExpandableCard(
            title = "Responsibilities of Members",
            icon = Icons.Outlined.Shield
        ) {
            BulletPointItem("Uphold Values", "Reflect SDA Christian principles in personal and business life.")
            BulletPointItem("Active Service", "Actively participate in meetings, projects, and weekly fellowships.")
            BulletPointItem("Financial Support", "Contribute financially toward association schemes and campaigns.")
            BulletPointItem("Respect Leadership", "Maintain mutual respect for leadership and fellow members.")
        }
    }
}

// ==========================================
// 4. GOVERNANCE & FINANCES TAB
// ==========================================
@Composable
private fun GovernanceTabContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HandbookExpandableCard(
            title = "Organizational Structure",
            icon = Icons.Outlined.Groups,
            defaultExpanded = true
        ) {
            Text(
                text = "The foundation operates under four primary governing tiers:\n\n" +
                        "1. General Assembly (Highest decision-making body)\n" +
                        "2. Executive Committee\n" +
                        "3. Advisory Board\n" +
                        "4. Specialized Subcommittees (Members can apply to join)",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }

        HandbookExpandableCard(
            title = "Financial Contributions & Profits",
            icon = Icons.Outlined.Balance
        ) {
            BulletPointItem("Subscriptions", "Regular membership fees and savings contributions to fund enterprises.")
            BulletPointItem("Financial Transparency", "Full audit transparency and financial reporting to members.")
            BulletPointItem("Profit Sharing", "Equitable guidelines for distributing profits generated from joint ventures.")
        }

        HandbookExpandableCard(
            title = "Disciplinary Measures & Appeals",
            icon = Icons.Outlined.Gavel
        ) {
            Text(
                text = "Steps for addressing misconduct:\n\n" +
                        "1. Formal verbal or written warning.\n" +
                        "2. Temporary suspension from association activities/benefits.\n" +
                        "3. Expulsion by vote if unrepentant.\n\n" +
                        "Members retain the right to submit an appeal to the Advisory Board.",
                fontSize = 14.sp,
                color = DarkText,
                lineHeight = 20.sp
            )
        }
    }
}

// ==========================================
// REUSABLE COMPONENTS
// ==========================================
@Composable
private fun HandbookExpandableCard(
    title: String,
    icon: ImageVector,
    defaultExpanded: Boolean = false,
    content: @Composable () -> Unit
) {
    var expanded by remember { mutableStateOf(defaultExpanded) }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = PrimaryOrange,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandMore else Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    content()
                }
            }
        }
    }
}

@Composable
private fun BulletPointItem(heading: String, body: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            fontWeight = FontWeight.Bold,
            color = PrimaryOrange,
            fontSize = 16.sp
        )
        Column {
            Text(
                text = heading,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = DarkText
            )
            Text(
                text = body,
                fontSize = 13.sp,
                color = DarkText.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )
        }
    }
}