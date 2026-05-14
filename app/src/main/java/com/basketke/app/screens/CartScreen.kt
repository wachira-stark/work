package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.data.model.CartItem
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.SupermarketLogo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController, viewModel: AppViewModel) {
    val cartItems by viewModel.cart.collectAsState()
    val supermarkets by viewModel.supermarkets.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        "My Cart", 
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
        },
        bottomBar = {
            if (cartItems.isNotEmpty()) {
                CartBottomBar(viewModel) {
                    navController.navigate(Screen.Checkout.route)
                }
            }
        }
    ) { padding ->
        if (cartItems.isEmpty()) {
            EmptyCartView { navController.navigate(Screen.Home.route) }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(BackgroundGray),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(cartItems) { item ->
                    val supermarket = supermarkets.find { it.id == item.supermarketId }
                    if (supermarket != null) {
                        CartItemRow(item, supermarket, viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(item: CartItem, supermarket: com.basketke.app.data.model.Supermarket, viewModel: AppViewModel) {
    val price = item.product.prices[supermarket.id.toString()] ?: 0
    
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(64.dp),
                shape = RoundedCornerShape(12.dp),
                color = BackgroundGray.copy(alpha = 0.5f)
            ) {
                DrawableImage(
                    drawableName = item.product.imageDrawable,
                    contentDescription = item.product.name,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.product.name, 
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold, 
                    color = TextDark
                )
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    SupermarketLogo(supermarket, size = 16.dp, cornerRadius = 4.dp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = supermarket.name, 
                        style = MaterialTheme.typography.labelMedium,
                        color = TextMuted
                    )
                }
                
                Text(
                    text = viewModel.formatPrice(price),
                    style = MaterialTheme.typography.titleMedium,
                    color = GreenPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(BackgroundGray, RoundedCornerShape(8.dp))
                        .padding(horizontal = 4.dp)
                ) {
                    IconButton(
                        onClick = { /* Decrease qty logic */ },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Remove, 
                            contentDescription = null, 
                            tint = TextDark,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    
                    Text(
                        text = "${item.quantity}", 
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold, 
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    
                    IconButton(
                        onClick = { viewModel.addToCart(item.product, item.supermarketId) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Add, 
                            contentDescription = null, 
                            tint = GreenPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                IconButton(
                    onClick = { viewModel.removeFromCart(item.product, item.supermarketId) },
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0xFFFEF2F2), CircleShape)
                ) {
                    Icon(
                        Icons.Rounded.DeleteOutline, 
                        contentDescription = "Remove", 
                        tint = RedAlert,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CartBottomBar(viewModel: AppViewModel, onCheckout: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 16.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Total amount", 
                    style = MaterialTheme.typography.titleMedium,
                    color = TextMuted
                )
                val total = viewModel.cart.value.sumOf { item ->
                    (item.product.prices[item.supermarketId.toString()] ?: 0) * item.quantity
                }
                Text(
                    text = viewModel.formatPrice(total),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark
                )
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            Button(
                onClick = onCheckout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    "Proceed to Checkout", 
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun EmptyCartView(onShopClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.ShoppingCart, contentDescription = null, modifier = Modifier.size(100.dp), tint = TextMuted.copy(alpha = 0.5f))
        Spacer(modifier = Modifier.height(24.dp))
        Text("Your cart is empty", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = TextDark)
        Text("Explore products and add them to your cart", color = TextMuted)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onShopClick,
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Start Shopping", modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
        }
    }
}
