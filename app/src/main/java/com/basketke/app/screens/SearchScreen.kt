package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.ImagePlaceholder
import com.basketke.app.ui.components.SupermarketLogo
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController, viewModel: AppViewModel) {
    var searchQuery by remember { mutableStateOf("") }
    val allProducts by viewModel.products.collectAsState()
    val filteredProducts = if (searchQuery.isEmpty()) {
        emptyList()
    } else {
        allProducts.filter { it.name.contains(searchQuery, ignoreCase = true) || it.category.contains(searchQuery, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(bottom = 12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBackIos, 
                                contentDescription = "Back", 
                                tint = TextDark,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 12.dp),
                            placeholder = { 
                                Text(
                                    "Search for groceries...", 
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = TextMuted 
                                ) 
                            },
                            leadingIcon = { 
                                Icon(
                                    Icons.Rounded.Search, 
                                    contentDescription = null, 
                                    tint = GreenPrimary,
                                    modifier = Modifier.size(22.dp)
                                ) 
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(
                                            Icons.Rounded.Cancel, 
                                            contentDescription = "Clear", 
                                            tint = TextMuted,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            },
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = BackgroundGray,
                                unfocusedContainerColor = BackgroundGray,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = GreenPrimary
                            ),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BackgroundGray)
        ) {
            if (searchQuery.isNotEmpty() && filteredProducts.isEmpty()) {
                EmptySearchState()
            } else if (searchQuery.isEmpty()) {
                SearchPlaceholder()
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredProducts) { product ->
                        SearchProductRow(product, viewModel) {
                            navController.navigate(Screen.Product.createRoute(product.id))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SearchProductRow(product: Product, viewModel: AppViewModel, onClick: () -> Unit) {
    val cheapestPrice = product.prices.values.minOrNull() ?: 0
    val cheapestSupermarket = viewModel.getCheapestSupermarket(product)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(12.dp),
                color = BackgroundGray.copy(alpha = 0.5f)
            ) {
                DrawableImage(
                    drawableName = product.imageDrawable,
                    contentDescription = product.name,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name, 
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold, 
                    color = TextDark
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SupermarketLogo(cheapestSupermarket, size = 16.dp, cornerRadius = 4.dp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "From ${viewModel.formatPrice(cheapestPrice)} at ${cheapestSupermarket.name}",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextMuted
                    )
                }
            }
            
            Icon(
                Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null, 
                tint = TextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun SearchPlaceholder() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(100.dp), tint = TextMuted.copy(alpha = 0.3f))
        Text("Search for products from all supermarkets", color = TextMuted)
    }
}

@Composable
fun EmptySearchState() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(64.dp), tint = TextMuted)
        Spacer(modifier = Modifier.height(16.dp))
        Text("No products found", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
        Text("Try searching with a different keyword", color = TextMuted)
    }
}

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview() {
    BasketKETheme {
        SearchScreen(rememberNavController(), AppViewModel())
    }
}