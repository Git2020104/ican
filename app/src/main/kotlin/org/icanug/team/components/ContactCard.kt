package org.icanug.team.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.icanug.team.R

// Authentic Brand Colors
private val FacebookBlue = Color(0xFF1877F2)
private val WhatsAppGreen = Color(0xFF25D366)
private val TwitterBlue = Color(0xFF1DA1F2)
private val PhoneOrange = Color(0xFFE58000)
private val EmailRed = Color(0xFFEA4335)
private val DarkTitleColor = Color(0xFF102A43)

@Composable
fun ContactCard(
    onPhoneClick: () -> Unit = {},
    onEmailClick: () -> Unit = {},
    onFacebookClick: () -> Unit = {},
    onTwitterClick: () -> Unit = {},
    onInstagramClick: () -> Unit = {},
    onLinkedInClick: () -> Unit = {},
    onWhatsAppClick: () -> Unit = {}
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // 1. Background image
            Image(
                painter = painterResource(id = R.drawable.bg_contacts_card),
                contentDescription = "Contacts background",
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // 2. Left Content Container (Constrained to 62% width so it doesn't overlap the agent)
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.62f)
                    .padding(start = 20.dp, top = 16.dp, bottom = 16.dp, end = 8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Connect With Us!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkTitleColor
                )

                Text(
                    text = "We are here to assist you 24/7",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = DarkTitleColor.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 2.dp, bottom = 14.dp)
                )

                // 3. Natural Social & Contact Badge Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Call / Phone
                    SocialBadgeButton(
                        onClick = onPhoneClick,
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = "Call Us",
                        badgeBg = PhoneOrange
                    )

                    // Email
                    SocialBadgeButton(
                        onClick = onEmailClick,
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Email Us",
                        badgeBg = EmailRed
                    )

                    // WhatsApp
                    SocialBadgeButton(
                        onClick = onWhatsAppClick,
                        painter = painterResource(id = R.drawable.ic_whatsapp),
                        contentDescription = "WhatsApp",
                        badgeBg = WhatsAppGreen
                    )

                    // Facebook
                    SocialBadgeButton(
                        onClick = onFacebookClick,
                        painter = painterResource(id = R.drawable.ic_facebook),
                        contentDescription = "Facebook",
                        badgeBg = FacebookBlue
                    )

                    // Twitter / X
                    SocialBadgeButton(
                        onClick = onTwitterClick,
                        painter = painterResource(id = R.drawable.ic_twitter),
                        contentDescription = "Twitter",
                        badgeBg = TwitterBlue
                    )
                }
            }
        }
    }
}

@Composable
private fun SocialBadgeButton(
    onClick: () -> Unit,
    contentDescription: String,
    badgeBg: Color,
    painter: Painter? = null,
    imageVector: ImageVector? = null
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = badgeBg,
        shadowElevation = 3.dp,
        modifier = Modifier.size(36.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            if (painter != null) {
                Icon(
                    painter = painter,
                    contentDescription = contentDescription,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            } else if (imageVector != null) {
                Icon(
                    imageVector = imageVector,
                    contentDescription = contentDescription,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}