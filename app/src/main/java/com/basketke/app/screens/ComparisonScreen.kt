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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.basketke.app.data.model.Product
import com.basketke.app.data.model.Supermarket
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.SupermarketLogo

import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@Composable
fun ComparisonScreen(navController: NavController, viewModel: AppViewModel) {
    var searchQuery by remember { mutableStateOf("") }
    val products by viewModel.products.collectAsState()
    val supermarkets by viewModel.supermarkets.collectAsState()

    val filteredProducts = remember(searchQuery, products) {
        if (searchQuery.isBlank()) products
        else products.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // TOP HEADER
        HeaderSection()

        // SEARCH BAR
        SearchBarSection(searchQuery) { searchQuery = it }

        if (searchQuery.isBlank()) {
            State1BeforeSearch(products, supermarkets, navController) { searchQuery = it }
        } else {
            State2AfterSearch(filteredProducts, searchQuery, supermarkets, viewModel)
        }
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(GreenPrimary)
            .padding(16.dp)
    ) {
        Text("Price Comparison", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Text("Find the best price across all supermarkets", fontSize = 12.sp, color = Color.White.copy(alpha = 0.75f))
    }
}

@Composable
fun SearchBarSection(query: String, onQueryChange: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search for a product to compare...", color = TextMuted) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = GreenPrimary) },
            trailingIcon = { Icon(Icons.Rounded.Tune, contentDescription = null, tint = TextMuted) },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenPrimary,
                unfocusedBorderColor = BorderGray,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            singleLine = true
        )
    }
}

@Composable
fun State1BeforeSearch(
    products: List<Product>,
    supermarkets: List<Supermarket>,
    navController: NavController,
    onProductClick: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            BannerSection()
        }

        item {
            SupermarketHeaderChips(supermarkets)
        }

        item {
            Text(
                "All Products",
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(products.chunked(2)) { rowProducts ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
            ) {
                rowProducts.forEach { product ->
                    Box(modifier = Modifier.weight(1f)) {
                        ProductGridCard(product, supermarkets) { onProductClick(product.name) }
                    }
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun BannerSection() {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = GreenLight)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.Info, contentDescription = null, tint = GreenPrimary)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Search any product to compare prices across Naivas, Quickmart and Carrefour",
                fontSize = 12.sp,
                color = TextDark
            )
        }
    }
}

@Composable
fun SupermarketHeaderChips(supermarkets: List<Supermarket>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Compare across:", fontSize = 12.sp, color = TextMuted)
        Spacer(modifier = Modifier.width(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(supermarkets) { sm ->
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(GreenLight)
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DrawableImage(
                        drawableName = sm.logoDrawable,
                        contentDescription = sm.name,
                        modifier = Modifier.size(20.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(sm.name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark)
                }
            }
        }
    }
}

@Composable
fun ProductGridCard(product: Product, supermarkets: List<Supermarket>, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(6.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column {
            DrawableImage(
                drawableName = product.imageDrawable,
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(Color(0xFFF5F5F5)),
                contentScale = ContentScale.Fit
            )

            Column(modifier = Modifier.padding(10.dp)) {
                Text(product.name, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextDark, maxLines = 2)
                Text(product.category, fontSize = 10.sp, color = TextMuted)

                Spacer(modifier = Modifier.height(8.dp))

                val cheapestPrice = product.prices.values.minOrNull() ?: 0

                product.prices.forEach { (smId, price) ->
                    val sm = supermarkets.find { it.id.toString() == smId }
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (sm != null) {
                            DrawableImage(
                                drawableName = sm.logoDrawable,
                                contentDescription = sm.name,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                contentScale = ContentScale.Fit
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(sm?.name ?: "", fontSize = 10.sp, color = TextMuted)
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            "KSh $price",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (price == cheapestPrice) GreenPrimary else TextDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(GreenLight)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text("BEST PRICE", color = GreenPrimary, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    Text("Compare", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun State2AfterSearch(
    filteredProducts: List<Product>,
    query: String,
    supermarkets: List<Supermarket>,
    viewModel: AppViewModel
) {
    if (filteredProducts.isEmpty()) {
        NoResultsState(query)
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Text(
                    "${filteredProducts.size} results for '$query'",
                    fontSize = 12.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            items(filteredProducts) { product ->
                ComparisonResultCard(product, supermarkets, viewModel)
            }
        }
    }
}

@Composable
fun ComparisonResultCard(product: Product, supermarkets: List<Supermarket>, viewModel: AppViewModel) {
    val cheapestPrice = product.prices.values.minOrNull() ?: 0
    val cheapestSmId = product.prices.entries.find { it.value == cheapestPrice }?.key
    val cheapestSm = supermarkets.find { it.id.toString() == cheapestSmId }
    val maxPrice = product.prices.values.maxOrNull() ?: 0
    val savings = maxPrice - cheapestPrice

    Surface(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                DrawableImage(
                    drawableName = product.imageDrawable,
                    contentDescription = product.name,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF5F5F5)),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(product.name, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                    Text(product.category, fontSize = 12.sp, color = TextMuted)
                    Text("Best deal at ${cheapestSm?.name}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GreenPrimary)
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = BackgroundGray)

            product.prices.forEach { (smId, price) ->
                val sm = supermarkets.find { it.id.toString() == smId }
                val isCheapest = price == cheapestPrice
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isCheapest) GreenLight else Color.Transparent)
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (sm != null) {
                        DrawableImage(
                            drawableName = sm.logoDrawable,
                            contentDescription = sm.name,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.White),
                            contentScale = ContentScale.Fit
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(sm?.name ?: "", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                        Text(sm?.deliveryTime ?: "", fontSize = 10.sp, color = TextMuted)
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "KSh $price.00",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isCheapest) GreenPrimary else TextDark
                        )
                        if (isCheapest) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(GreenPrimary)
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text("BEST PRICE", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (savings > 0) {
                    Text("Save KSh $savings", color = OrangeAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                OutlinedButton(
                    onClick = { if (cheapestSmId != null) viewModel.addToCart(product, cheapestSmId.toInt()) },
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GreenPrimary),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text("Add to Cart", color = GreenPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun NoResultsState(query: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.SearchOff, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
        Spacer(modifier = Modifier.height(16.dp))
        Text("No products found for '$query'", fontWeight = FontWeight.Bold, color = TextDark)
        Text("Try searching with a different keyword", color = TextMuted, fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun ComparisonScreenPreview() {
    BasketKETheme {
        ComparisonScreen(rememberNavController(), AppViewModel())
    }
}
