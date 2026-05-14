package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.basketke.app.data.MockData
import com.basketke.app.data.model.SupermarketAccount
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.ui.components.SupermarketLogo
import com.basketke.app.data.model.Supermarket

import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController, viewModel: AppViewModel) {
    val accounts by viewModel.supermarketAccounts.collectAsState()
    val totalPoints = viewModel.getTotalPoints()
    val totalSaved = viewModel.getTotalSaved()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "My Profile", 
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold 
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GreenPrimary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
        ) {
            // SECTION A — PROFILE HEADER CARD
            item {
                ProfileHeader(totalPoints, totalSaved)
            }

            // SECTION B — QUICK STATS ROW
            item {
                QuickStatsRow(totalPoints)
            }

            // SECTION C — CONNECTED ACCOUNTS
            item {
                ConnectedAccountsSection(navController, accounts)
            }

            // SECTION D — MY ORDERS
            item {
                MyOrdersSection(navController)
            }

            // SECTION E — SETTINGS LIST
            item {
                SettingsList(navController)
            }

            // SECTION F — LOGOUT BUTTON
            item {
                LogoutButton {
                    // authViewModel.logout() logic
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ProfileHeader(totalPoints: Int, totalSaved: Int) {
    val gradient = Brush.verticalGradient(
        colors = listOf(GreenDark, GreenPrimary)
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = GreenPrimary,
        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .background(gradient)
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Profile Avatar
                Box(
                    modifier = Modifier.size(80.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f),
                        border = androidx.compose.foundation.BorderStroke(2.dp, Color.White)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                "MM", 
                                color = Color.White, 
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    
                    Surface(
                        modifier = Modifier.size(28.dp),
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Rounded.CameraAlt, 
                                contentDescription = null, 
                                size = 14.dp, 
                                tint = GreenPrimary
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 20.dp)
                ) {
                    Text(
                        "Michael Musungu", 
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold, 
                        color = Color.White
                    )
                    Text(
                        "michael@basketke.app", 
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.2f), CircleShape)
                        .size(40.dp)
                ) {
                    Icon(
                        Icons.Rounded.Edit, 
                        contentDescription = "Edit Profile", 
                        tint = Color.White,
                        size = 18.dp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Loyalty card strip
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White.copy(alpha = 0.15f),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "My Points", 
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "$totalPoints", 
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, 
                            color = Color.White
                        )
                    }
                    VerticalDivider(
                        modifier = Modifier.height(24.dp),
                        color = Color.White.copy(alpha = 0.3f)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Member Since", 
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "2024", 
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, 
                            color = Color.White
                        )
                    }
                    VerticalDivider(
                        modifier = Modifier.height(24.dp),
                        color = Color.White.copy(alpha = 0.3f)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Total Saved", 
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "KSh $totalSaved", 
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold, 
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuickStatsRow(totalPoints: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard("12", "Orders", Modifier.weight(1f))
        StatCard("8", "Wishlist", Modifier.weight(1f))
        StatCard("$totalPoints", "Rewards", Modifier.weight(1f))
    }
}

@Composable
private fun StatCard(number: String, label: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(number, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = GreenPrimary)
            Text(label, fontSize = 11.sp, color = TextMuted)
        }
    }
}

@Composable
fun ConnectedAccountsSection(navController: NavController, accounts: List<SupermarketAccount>) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            "My Supermarket Accounts",
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TextDark,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(accounts) { account ->
                ConnectedAccountCard(account) {
                    navController.navigate(Screen.ConnectAccounts.route)
                }
            }
        }
    }
}

@Composable
fun ConnectedAccountCard(account: SupermarketAccount, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(130.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SupermarketLogo(
                supermarket = Supermarket(
                    name = account.supermarketName,
                    colorHex = account.colorHex,
                    logoDrawable = account.logoDrawable
                ),
                size = 40.dp,
                cornerRadius = 10.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(account.supermarketName, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
            
            if (account.isConnected) {
                Text("${account.points} pts", fontSize = 10.sp, color = GreenPrimary, fontWeight = FontWeight.Bold)
            } else {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = onClick,
                    modifier = Modifier.height(28.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GreenPrimary),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                ) {
                    Text("Connect", color = GreenPrimary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun MyOrdersSection(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("My Orders", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
            Text(
                "View all",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = GreenPrimary,
                modifier = Modifier.clickable { navController.navigate(Screen.OrderHistory.route) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Rounded.Receipt, contentDescription = null, modifier = Modifier.size(40.dp), tint = Color.LightGray)
                Spacer(modifier = Modifier.height(8.dp))
                Text("No orders yet", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
                Text("Start shopping to see your orders here", fontSize = 12.sp, color = TextMuted)
                Spacer(modifier = Modifier.height(8.dp))
                TextButton(onClick = { navController.navigate(Screen.Home.route) }) {
                    Text("Shop Now", color = GreenPrimary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SettingsList(navController: NavController) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column {
            SettingsRow(Icons.Rounded.Notifications, "Offer Alerts & Notifications")
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.LocationOn, "Saved Addresses")
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.Receipt, "Order History") { navController.navigate(Screen.OrderHistory.route) }
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.Link, "Connected Accounts") { navController.navigate(Screen.ConnectAccounts.route) }
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.HelpOutline, "Help and Support")
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.Info, "About BasketKE") { navController.navigate(Screen.About.route) }
            Divider(color = BorderGray, thickness = 0.5.dp)
            SettingsRow(Icons.Rounded.Security, "Privacy and Security")
        }
    }
}

@Composable
fun SettingsRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(40.dp),
            shape = RoundedCornerShape(12.dp),
            color = GreenLight
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, size = 22.dp, tint = GreenPrimary)
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label, 
            modifier = Modifier.weight(1f), 
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold, 
            color = TextDark
        )
        Icon(
            Icons.AutoMirrored.Rounded.KeyboardArrowRight, 
            contentDescription = null, 
            size = 20.dp, 
            tint = TextMuted
        )
    }
}

@Composable
fun LogoutButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(52.dp),
        shape = RoundedCornerShape(14.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, RedAlert)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.Logout, contentDescription = null, size = 20.dp, tint = RedAlert)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Logout", color = RedAlert, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun Icon(icon: androidx.compose.ui.graphics.vector.ImageVector, contentDescription: String?, size: androidx.compose.ui.unit.Dp, tint: Color) {
    Icon(
        imageVector = icon,
        contentDescription = contentDescription,
        modifier = Modifier.size(size),
        tint = tint
    )
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    BasketKETheme {
        ProfileScreen(rememberNavController(), AppViewModel())
    }
}
