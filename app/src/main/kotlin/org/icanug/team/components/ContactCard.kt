package org.icanug.team.components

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
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.icanug.team.R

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
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        // 1. Background image
        Image(
            painter = painterResource(id = R.drawable.bg_contacts_card),
            contentDescription = "Contacts background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // 2. Gradient overlay for contrast
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x33000000), // Subtle dark tint at the top
                            Color(0xCC000000)  // Darker gradient towards the bottom
                        )
                    )
                )
        )

        // 3. Content layout (Placed ABOVE background & gradient)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 20.dp, top = 65.dp),
            //verticalArrangement = Arrangement.SpaceBetween,
            //horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Text
            Text(
                text = "Connect with US via!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Start,
                maxLines = 1
            )

            // Social Media & Contact Icons Row
            Row(
                modifier = Modifier.fillMaxWidth() .padding(end = 75.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Facebook
                IconButton(onClick = onFacebookClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_facebook),
                        contentDescription = "Facebook",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Call / Phone Icon
                IconButton(onClick = onPhoneClick) {
                    Icon(
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = "Call Us",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Email Icon
                IconButton(onClick = onEmailClick) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Email Us",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // WhatsApp
                IconButton(onClick = onWhatsAppClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_whatsapp),
                        contentDescription = "WhatsApp",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Twitter
                IconButton(onClick = onTwitterClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_twitter),
                        contentDescription = "Twitter",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}