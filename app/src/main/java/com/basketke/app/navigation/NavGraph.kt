package com.basketke.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.basketke.app.screens.*
import com.basketke.app.viewmodel.AppViewModel
import com.basketke.app.viewmodel.AuthViewModel

sealed class Screen(val route: String) {
    object Splash            : Screen("splash")
    object Login             : Screen("login")
    object Register          : Screen("register")
    object Home              : Screen("home")
    object Supermarket       : Screen("supermarket/{supermarketId}") {
        fun createRoute(id: Int) = "supermarket/$id"
    }
    object Product           : Screen("product/{productId}") {
        fun createRoute(id: Int) = "product/$id"
    }
    object Cart              : Screen("cart")
    object Checkout          : Screen("checkout")
    object OrderSuccess      : Screen("order_success")
    object Notifications     : Screen("notifications")
    object Search            : Screen("search")
    object Profile           : Screen("profile")
    object ConnectAccounts   : Screen("connect_accounts")
    object OrderHistory      : Screen("order_history")
    object About             : Screen("about")
    object Comparison        : Screen("comparison")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: AppViewModel,
    authViewModel: AuthViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController, viewModel, authViewModel)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController, authViewModel)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController, authViewModel)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }
        composable(
            route = Screen.Supermarket.route,
            arguments = listOf(navArgument("supermarketId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("supermarketId") ?: return@composable
            SupermarketScreen(navController, viewModel, id)
        }
        composable(
            route = Screen.Product.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("productId") ?: return@composable
            ProductScreen(navController, viewModel, id)
        }
        composable(Screen.Cart.route) {
            CartScreen(navController, viewModel)
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController, viewModel)
        }
        composable(Screen.OrderSuccess.route) {
            OrderSuccessScreen(navController, viewModel)
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(navController, viewModel)
        }
        composable(Screen.Search.route) {
            SearchScreen(navController, viewModel)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController, viewModel)
        }
        composable(Screen.ConnectAccounts.route) {
            ConnectAccountsScreen(navController, viewModel)
        }
        composable(Screen.OrderHistory.route) {
            OrderHistoryScreen(navController, viewModel)
        }
        composable(Screen.About.route) {
            AboutScreen(navController, viewModel)
        }
        composable(Screen.Comparison.route) {
            ComparisonScreen(navController, viewModel)
        }
    }
}
