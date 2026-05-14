package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.data.model.Product
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.SupermarketLogo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupermarketScreen(navController: NavController, viewModel: AppViewModel, supermarketId: Int) {
    val supermarkets by viewModel.supermarkets.collectAsState()
    val products by viewModel.products.collectAsState()
    
    val supermarket = supermarkets.find { it.id == supermarketId } ?: return
    val supermarketProducts = products.filter { it.prices.containsKey(supermarketId.toString()) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        supermarket.name, 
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
                actions = {
                    IconButton(
                        onClick = { navController.navigate(Screen.Search.route) },
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .background(Color.White.copy(alpha = 0.9f), CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Search, 
                            "Search", 
                            tint = TextDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GreenPrimary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
        ) {
            // Supermarket Info Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = GreenPrimary,
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(72.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White
                    ) {
                        DrawableImage(
                            drawableName = supermarket.logoDrawable,
                            contentDescription = "${supermarket.name} logo",
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(20.dp))
                    
                    Column {
                        Text(
                            text = "${supermarket.branches} Branches available", 
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Rounded.Star, 
                                    contentDescription = null, 
                                    tint = Color(0xFFFFD700), 
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${supermarket.rating} Rating", 
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White, 
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Available Products",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                
                Surface(
                    color = GreenLight,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${supermarketProducts.size} Items",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = GreenPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(supermarketProducts) { product ->
                    ProductGridItem(product, supermarketId, viewModel) {
                        navController.navigate(Screen.Product.createRoute(product.id))
                    }
                }
            }
        }
    }
}

@Composable
fun ProductGridItem(product: Product, supermarketId: Int, viewModel: AppViewModel, onClick: () -> Unit) {
    val price = product.prices[supermarketId.toString()] ?: 0
    
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                shape = RoundedCornerShape(12.dp),
                color = BackgroundGray.copy(alpha = 0.5f)
            ) {
                DrawableImage(
                    drawableName = product.imageDrawable,
                    contentDescription = product.name,
                    modifier = Modifier
                        .padding(12.dp)
                        .fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = product.name, 
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold, 
                maxLines = 1, 
                color = TextDark
            )
            
            Text(
                text = product.category, 
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = viewModel.formatPrice(price),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = GreenPrimary
                )
                
                Surface(
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { viewModel.addToCart(product, supermarketId) },
                    shape = CircleShape,
                    color = GreenPrimary
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Rounded.Add, 
                            contentDescription = "Add", 
                            tint = Color.White, 
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}
