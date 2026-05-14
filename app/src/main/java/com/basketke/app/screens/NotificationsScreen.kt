package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.data.model.AppNotification
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(navController: NavController, viewModel: AppViewModel) {
    val notifications by viewModel.notifications.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "Notifications", 
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold 
                    ) 
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .padding(8.dp)
                            .background(Color.White.copy(alpha = 0.9f), CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBackIos, 
                            contentDescription = "Back", 
                            tint = TextDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundGray,
                    titleContentColor = TextDark
                )
            )
        }
    ) { padding ->
        if (notifications.isEmpty()) {
            EmptyNotificationsView()
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(BackgroundGray)
            ) {
                items(notifications) { notification ->
                    NotificationItem(notification)
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = BorderGray.copy(alpha = 0.5f), 
                        thickness = 1.dp
                    )
                }
            }
        }
    }
}

@Composable
fun NotificationItem(notification: AppNotification) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = if (notification.isUnread) Color.White else Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = if (notification.isUnread) GreenLight else Color.White,
                border = if (!notification.isUnread) androidx.compose.foundation.BorderStroke(1.dp, BorderGray) else null
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Rounded.Notifications,
                        contentDescription = null,
                        tint = if (notification.isUnread) GreenPrimary else TextMuted,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = notification.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (notification.isUnread) FontWeight.Bold else FontWeight.SemiBold,
                    color = TextDark
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = notification.body, 
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (notification.isUnread) TextDark.copy(alpha = 0.8f) else TextMuted
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = notification.time, 
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted.copy(alpha = 0.7f)
                )
            }
            
            if (notification.isUnread) {
                Box(
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .size(10.dp)
                        .background(RedAlert, CircleShape)
                        .border(2.dp, Color.White, CircleShape)
                )
            }
        }
    }
}

@Composable
fun EmptyNotificationsView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.Notifications, contentDescription = null, modifier = Modifier.size(100.dp), tint = TextMuted.copy(alpha = 0.5f))
        Spacer(modifier = Modifier.height(24.dp))
        Text("No notifications yet", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = TextDark)
        Text("We'll notify you about price drops and offers", color = TextMuted)
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenPreview() {
    BasketKETheme {
        NotificationsScreen(rememberNavController(), AppViewModel())
    }
}