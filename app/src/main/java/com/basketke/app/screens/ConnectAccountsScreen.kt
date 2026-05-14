package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.data.model.SupermarketAccount
import com.basketke.app.ui.components.SupermarketLogo
import com.basketke.app.data.model.Supermarket
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConnectAccountsScreen(navController: NavController, viewModel: AppViewModel) {
    val accounts by viewModel.supermarketAccounts.collectAsState()
    var selectedAccount by remember { mutableStateOf<SupermarketAccount?>(null) }
    var showConnectDialog by remember { mutableStateOf(false) }
    var showDisconnectDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Connect Accounts", 
                            color = Color.White, 
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            "Link your accounts for rewards", 
                            color = Color.White.copy(alpha = 0.8f), 
                            fontSize = 11.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenPrimary)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
                .navigationBarsPadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(accounts) { account ->
                SupermarketConnectCard(
                    account = account,
                    onConnectClick = {
                        selectedAccount = account
                        if (account.isConnected) {
                            showDisconnectDialog = true
                        } else {
                            showConnectDialog = true
                        }
                    }
                )
            }
        }

        if (showConnectDialog && selectedAccount != null) {
            AlertDialog(
                onDismissRequest = { showConnectDialog = false },
                title = { Text("Connect to ${selectedAccount?.supermarketName}") },
                text = { 
                    Column {
                        Text("To link your account, please enter your loyalty card number or phone number associated with ${selectedAccount?.supermarketName}.")
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = "",
                            onValueChange = {},
                            label = { Text("Loyalty Card / Phone Number") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.connectAccount(selectedAccount!!.id)
                            showConnectDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                    ) {
                        Text("Connect")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showConnectDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }

        if (showDisconnectDialog && selectedAccount != null) {
            AlertDialog(
                onDismissRequest = { showDisconnectDialog = false },
                title = { Text("Disconnect Account") },
                text = { Text("Are you sure you want to disconnect your ${selectedAccount?.supermarketName} account? You will lose access to live points and personalized offers.") },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.disconnectAccount(selectedAccount!!.id)
                            showDisconnectDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RedAlert)
                    ) {
                        Text("Disconnect")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDisconnectDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@Composable
fun SupermarketConnectCard(account: SupermarketAccount, onConnectClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SupermarketLogo(
                supermarket = Supermarket(
                    name = account.supermarketName,
                    colorHex = account.colorHex,
                    logoDrawable = account.logoDrawable
                ),
                size = 48.dp,
                cornerRadius = 10.dp
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Middle: Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = account.supermarketName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = TextDark
                )
                if (account.isConnected) {
                    Text(
                        text = "Connected • ${account.points} Points",
                        fontSize = 12.sp,
                        color = GreenPrimary,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(
                        text = account.description,
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }

            // Right: Connect/Disconnect Button
            Button(
                onClick = onConnectClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (account.isConnected) Color.LightGray else Color(android.graphics.Color.parseColor(account.colorHex))
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp)
            ) {
                Text(if (account.isConnected) "Manage" else "Connect", fontSize = 12.sp, color = if (account.isConnected) TextDark else Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConnectAccountsScreenPreview() {
    BasketKETheme {
        ConnectAccountsScreen(rememberNavController(), AppViewModel())
    }
}