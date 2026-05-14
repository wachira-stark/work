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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.SupermarketLogo
import com.basketke.app.data.model.Offer
import com.basketke.app.data.model.Supermarket
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@Composable
fun HomeScreen(navController: NavController, viewModel: AppViewModel) {
    val supermarkets by viewModel.supermarkets.collectAsState()
    val offers by viewModel.offers.collectAsState()
    val accounts by viewModel.supermarketAccounts.collectAsState()
    val unreadCount = viewModel.getUnreadCount()

    val sortedOffers = remember(offers) {
        offers.sortedBy { it.offerEndDate }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundGray
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            // SECTION A — TOP HEADER BAR
            item {
                HeaderSection(unreadCount, navController)
            }

            // SECTION B — SEARCH BAR
            item {
                SearchBarSection(navController)
            }

            // SECTION C — CONNECT ACCOUNTS ROW
            item {
                ConnectAccountsHomeRow(accounts, navController, viewModel)
            }

            // SECTION D — NEARBY SUPERMARKETS
            item {
                NearbySupermarketsSection(supermarkets, navController)
            }

            // SECTION E — OFFERS SECTION
            item {
                OffersSection(sortedOffers, unreadCount)
            }

            // SECTION F — MAP SECTION
            item {
                MapSection(supermarkets, navController)
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun HeaderSection(unreadCount: Int, navController: NavController) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp,
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(GreenPrimary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.ShoppingCart,
                    contentDescription = null,
                    tint = GreenPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "MartHub",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextDark
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = GreenPrimary
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        "Nairobi, Kenya",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }

            IconButton(
                onClick = { navController.navigate(Screen.Notifications.route) },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(BackgroundGray)
            ) {
                BadgedBox(
                    badge = {
                        if (unreadCount > 0) {
                            Badge(containerColor = RedAlert, contentColor = Color.White) {
                                Text(unreadCount.toString())
                            }
                        }
                    }
                ) {
                    Icon(Icons.Rounded.Notifications, contentDescription = "Notifications", tint = TextDark)
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(GreenLight)
                    .clickable { navController.navigate(Screen.Profile.route) },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Person, contentDescription = "Profile", tint = GreenPrimary)
            }
        }
    }
}

@Composable
fun SearchBarSection(navController: NavController) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .fillMaxWidth()
            .height(56.dp)
            .clickable { navController.navigate(Screen.Search.route) },
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.Search, contentDescription = null, tint = GreenPrimary)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Search products, stores...",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Rounded.Tune, contentDescription = "Filter", tint = TextMuted, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
fun ConnectAccountsHomeRow(accounts: List<com.basketke.app.data.model.SupermarketAccount>, navController: NavController, viewModel: AppViewModel) {
    Column(modifier = Modifier.padding(top = 4.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Your Accounts", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
            TextButton(onClick = { navController.navigate(Screen.ConnectAccounts.route) }) {
                Text("View all", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GreenPrimary)
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(accounts) { account ->
                val supermarket = viewModel.supermarkets.collectAsState().value.find { it.name == account.supermarketName }
                if (supermarket != null) {
                    SupermarketLogo(
                        supermarket = supermarket,
                        size = 36.dp,
                        cornerRadius = 8.dp
                    )
                } else {
                    DrawableImage(
                        drawableName = account.logoDrawable,
                        contentDescription = "${account.supermarketName} logo",
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { navController.navigate(Screen.ConnectAccounts.route) },
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
    }
}

@Composable
fun NearbySupermarketsSection(supermarkets: List<Supermarket>, navController: NavController) {
    Column(modifier = Modifier.padding(top = 12.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Supermarkets Near You", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
            Text("See all", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GreenPrimary)
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(supermarkets) { supermarket ->
                NearbySupermarketCard(supermarket) {
                    navController.navigate(Screen.Supermarket.createRoute(supermarket.id))
                }
            }
        }
    }
}

@Composable
fun NearbySupermarketCard(supermarket: Supermarket, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column {
            Box {
                DrawableImage(
                    drawableName = supermarket.storeDrawable,
                    contentDescription = "${supermarket.name} store",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.TopEnd),
                    color = Color.White.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Star, null, tint = OrangeAccent, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = supermarket.rating.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }
                }
            }
            
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = supermarket.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextDark,
                    maxLines = 1
                )
                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.AutoMirrored.Rounded.DirectionsWalk, 
                        null, 
                        tint = GreenPrimary, 
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "800m away",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }
            }
        }
    }
}

@Composable
fun OffersSection(offers: List<Offer>, count: Int) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Current Offers", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextDark)
            TextButton(onClick = { }) {
                Text("See All", color = GreenPrimary, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        offers.forEach { offer ->
            OfferCard(offer)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun OfferCard(offer: Offer) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .height(IntrinsicSize.Min)
        ) {
            Box {
                DrawableImage(
                    drawableName = offer.imageDrawable,
                    contentDescription = offer.title,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier.padding(6.dp),
                    color = RedAlert,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "SAVE",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val viewModel: AppViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                        val supermarkets by viewModel.supermarkets.collectAsState()
                        val sm = supermarkets.find { it.name == offer.supermarketName }
                        
                        if (sm != null) {
                            SupermarketLogo(supermarket = sm, size = 18.dp, cornerRadius = 4.dp)
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Text(
                            offer.supermarketName,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextMuted
                        )
                    }

                    Text(
                        offer.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextDark,
                        maxLines = 1,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        offer.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted,
                        maxLines = 2,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = GreenLight,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            "Ends ${offer.offerEndLabel}",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            color = GreenDark,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = GreenPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MapSection(supermarkets: List<Supermarket>, navController: NavController) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)) {
        Text("Find Supermarkets on Map", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
        Text("Tap the map to explore supermarkets near you", fontSize = 11.sp, color = TextMuted)
        
        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(3.dp)
        ) {
            Column {
                val nairobi = LatLng(-1.2921, 36.8219)
                val cameraPositionState = rememberCameraPositionState {
                    position = CameraPosition.fromLatLngZoom(nairobi, 13f)
                }

                Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(16.dp))
                ) {
                    GoogleMap(
                        modifier = Modifier.fillMaxSize(),
                        cameraPositionState = cameraPositionState
                    ) {
                        supermarkets.forEach { sm ->
                            val position = when (sm.name) {
                                "Naivas" -> LatLng(-1.2900, 36.8150)
                                "Quickmart" -> LatLng(-1.2950, 36.8280)
                                "Carrefour" -> LatLng(-1.3000, 36.8100)
                                "Cleanshelf" -> LatLng(-1.2870, 36.8200)
                                "Foodplus" -> LatLng(-1.2980, 36.8320)
                                "Magunas" -> LatLng(-1.3020, 36.8050)
                                "Mathais" -> LatLng(-1.2850, 36.8250)
                                else -> LatLng(-1.2921, 36.8219)
                            }
                            Marker(
                                state = MarkerState(position = position),
                                title = sm.name,
                                snippet = "Tap to view products",
                                onInfoWindowClick = { navController.navigate(Screen.Supermarket.createRoute(sm.id)) }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    supermarkets.take(3).forEach { sm ->
                        MiniSupermarketChip(sm) {
                            navController.navigate(Screen.Supermarket.createRoute(sm.id))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MiniSupermarketChip(supermarket: Supermarket, onClick: () -> Unit) {
    Row(
        modifier = Modifier.clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        SupermarketLogo(supermarket = supermarket, size = 20.dp, cornerRadius = 4.dp)
        Spacer(modifier = Modifier.width(4.dp))
        Column {
            Text(supermarket.name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("0.8 km", fontSize = 10.sp, color = GreenPrimary)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    BasketKETheme {
        HomeScreen(rememberNavController(), AppViewModel())
    }
}
