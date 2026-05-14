package com.basketke.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.basketke.app.navigation.NavGraph
import com.basketke.app.navigation.Screen
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasketKETheme {
                val navController = rememberNavController()
                val viewModel: AppViewModel = viewModel()
                val authViewModel: AuthViewModel = viewModel()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val cartItems by viewModel.cart.collectAsState()
                val unreadCount = viewModel.getUnreadCount()

                val showBottomBar = currentDestination?.route !in listOf(
                    Screen.Splash.route, 
                    Screen.Login.route,
                    Screen.Register.route
                )

                Scaffold(
                    bottomBar = {
                        if (showBottomBar) {
                            Column {
                                Divider(color = BorderGray, thickness = 1.dp)
                                NavigationBar(
                                    containerColor = Color.White,
                                    tonalElevation = 0.dp
                                ) {
                                    val items = listOf(
                                        Triple(Screen.Home, "Home", Icons.Rounded.Home),
                                        Triple(Screen.Search, "Search", Icons.Rounded.Search),
                                        Triple(Screen.Comparison, "Compare", Icons.Rounded.Compare),
                                        Triple(Screen.Cart, "Cart", Icons.Rounded.ShoppingCart),
                                        Triple(Screen.Notifications, "Alerts", Icons.Rounded.Notifications),
                                        Triple(Screen.Profile, "Profile", Icons.Rounded.Person)
                                    )

                                    items.forEach { (screen, label, icon) ->
                                        val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                                        
                                        NavigationBarItem(
                                            icon = {
                                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                    BadgedBox(
                                                        badge = {
                                                            if (screen == Screen.Cart && cartItems.isNotEmpty()) {
                                                                val count = cartItems.sumOf { it.quantity }
                                                                Badge(
                                                                    containerColor = OrangeAccent,
                                                                    contentColor = Color.White
                                                                ) { Text(count.toString()) }
                                                            } else if (screen == Screen.Notifications && unreadCount > 0) {
                                                                Badge(
                                                                    containerColor = RedAlert,
                                                                    contentColor = Color.White
                                                                ) { Text(unreadCount.toString()) }
                                                            }
                                                        }
                                                    ) {
                                                        Icon(
                                                            icon, 
                                                            contentDescription = label,
                                                            tint = if (isSelected) GreenPrimary else TextMuted
                                                        )
                                                    }
                                                    if (isSelected) {
                                                        Box(
                                                            modifier = Modifier
                                                                .padding(top = 4.dp)
                                                                .size(4.dp)
                                                                .background(GreenPrimary, CircleShape)
                                                        )
                                                    }
                                                }
                                            },
                                            label = { 
                                                Text(
                                                    label, 
                                                    color = if (isSelected) GreenPrimary else TextMuted,
                                                    fontSize = 10.sp
                                                ) 
                                            },
                                            selected = isSelected,
                                            colors = NavigationBarItemDefaults.colors(
                                                indicatorColor = Color.Transparent
                                            ),
                                            onClick = {
                                                navController.navigate(screen.route) {
                                                    popUpTo(navController.graph.findStartDestination().id) {
                                                        saveState = true
                                                    }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavGraph(
                            navController = navController,
                            viewModel = viewModel,
                            authViewModel = authViewModel
                        )
                    }
                }
            }
        }
    }
}