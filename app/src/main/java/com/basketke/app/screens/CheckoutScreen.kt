package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavController, viewModel: AppViewModel) {
    val currentUser by viewModel.currentUser.collectAsState()
    val cartTotal = viewModel.getCartTotal()
    val deliveryFee = 150
    val total = cartTotal + deliveryFee
    
    var showMpesaDialog by remember { mutableStateOf(false) }
    var phoneNumber by remember { mutableStateOf(currentUser?.phone ?: "") }
    var isProcessing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    // Update phone number if currentUser loads later
    LaunchedEffect(currentUser) {
        if (phoneNumber.isEmpty() && !currentUser?.phone.isNullOrEmpty()) {
            phoneNumber = currentUser?.phone ?: ""
        }
    }

    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            TopAppBar(
                title = { Text("Checkout", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenPrimary)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    CheckoutSection("Delivery Address", Icons.Rounded.LocationOn) {
                        Text(currentUser?.fullName ?: "Guest User", fontWeight = FontWeight.Bold, color = TextDark)
                        Text("Nairobi, Kenya", color = TextMuted, fontSize = 14.sp)
                        Text("Apartment 4B, Green Estate", color = TextMuted, fontSize = 14.sp)
                    }
                }
                
                item {
                    CheckoutSection("Payment Method", Icons.Rounded.Payment) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.AccountBalanceWallet, contentDescription = null, tint = GreenPrimary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("M-Pesa Express", fontWeight = FontWeight.Bold, color = TextDark)
                        }
                    }
                }

                item {
                    CheckoutSection("Order Summary", Icons.AutoMirrored.Rounded.List) {
                        SummaryRow("Subtotal", viewModel.formatPrice(cartTotal))
                        SummaryRow("Delivery Fee", viewModel.formatPrice(deliveryFee))
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = BackgroundGray)
                        SummaryRow("Total", viewModel.formatPrice(total), isTotal = true)
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                color = Color.White,
                shadowElevation = 12.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Button(
                        onClick = { showMpesaDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            "Pay ${viewModel.formatPrice(total)}",
                            modifier = Modifier.padding(vertical = 8.dp),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        if (showMpesaDialog) {
            AlertDialog(
                onDismissRequest = { if (!isProcessing) showMpesaDialog = false },
                title = { Text("M-Pesa Express", fontWeight = FontWeight.Bold) },
                text = {
                    Column {
                        Text("Enter your M-Pesa phone number to receive a payment prompt.", fontSize = 14.sp, color = TextMuted)
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = { if (it.length <= 10) phoneNumber = it },
                            label = { Text("Phone Number (e.g. 0712...)") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            enabled = !isProcessing
                        )
                        if (isProcessing) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = GreenPrimary, strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("Sending STK Push...", color = GreenPrimary, fontSize = 14.sp)
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            isProcessing = true
                            scope.launch {
                                delay(2500) // Simulate STK Push delay
                                isProcessing = false
                                showMpesaDialog = false
                                viewModel.clearCart()
                                navController.navigate(Screen.OrderSuccess.route)
                            }
                        },
                        enabled = phoneNumber.length >= 10 && !isProcessing,
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                    ) {
                        Text("Request Prompt")
                    }
                },
                dismissButton = {
                    if (!isProcessing) {
                        TextButton(onClick = { showMpesaDialog = false }) {
                            Text("Cancel", color = TextMuted)
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun CheckoutSection(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun SummaryRow(label: String, amount: String, isTotal: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = if (isTotal) TextDark else TextMuted, fontWeight = if (isTotal) FontWeight.Bold else FontWeight.Normal)
        Text(amount, color = if (isTotal) GreenPrimary else TextDark, fontWeight = FontWeight.Bold, fontSize = if (isTotal) 18.sp else 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun CheckoutScreenPreview() {
    BasketKETheme {
        CheckoutScreen(rememberNavController(), AppViewModel())
    }
}