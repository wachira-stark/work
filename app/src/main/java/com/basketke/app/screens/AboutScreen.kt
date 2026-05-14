package com.basketke.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.basketke.app.ui.components.DrawableImage
import com.basketke.app.ui.components.ImagePlaceholder
import com.basketke.app.ui.components.SupermarketLogo
import com.basketke.app.data.model.Supermarket
import com.basketke.app.ui.theme.*
import com.basketke.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController, viewModel: AppViewModel) {
    Scaffold(
        modifier = Modifier.statusBarsPadding(),
        topBar = {
            TopAppBar(
                title = { Text("About BasketKE", color = Color.White, fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(GreenPrimary, GreenLight)
                        )
                    )
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    DrawableImage(
                        drawableName = "grocery_shoping_basket",
                        contentDescription = "BasketKE Logo",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(20.dp))
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("BasketKE", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = GreenDark)
                    Text("Version 1.0.0", color = GreenDark.copy(alpha = 0.6f))
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoCard(
                    title = "Our Mission",
                    content = "BasketKE was built to help Kenyan families shop smarter. We aggregate products from major supermarkets so you can compare prices, find the best deals near you, and save money every single day."
                )

                InfoCard(title = "Supported Supermarkets") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        viewModel.supermarkets.collectAsState().value.forEach { sm ->
                            SupermarketRow(sm)
                        }
                    }
                }

                InfoCard(title = "Contact Us") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        ContactRow(Icons.Rounded.Email, "support@basketke.co.ke")
                        ContactRow(Icons.Rounded.Phone, "+254 700 000 000")
                        ContactRow(Icons.Rounded.Language, "www.basketke.co.ke")
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Made with love in Kenya",
                color = TextMuted,
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}

@Composable
fun InfoCard(title: String, content: String? = null, children: @Composable (() -> Unit)? = null) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
            Spacer(modifier = Modifier.height(8.dp))
            if (content != null) {
                Text(content, color = TextMuted, fontSize = 14.sp, lineHeight = 20.sp)
            }
            children?.invoke()
        }
    }
}

@Composable
fun SupermarketRow(supermarket: Supermarket) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        SupermarketLogo(supermarket, size = 32.dp, cornerRadius = 8.dp)
        Spacer(modifier = Modifier.width(12.dp))
        Text(supermarket.name, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), color = TextDark)
        Surface(
            color = GreenLight,
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                "Connected",
                fontSize = 10.sp,
                color = GreenPrimary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, color = TextMuted, fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    BasketKETheme {
        AboutScreen(rememberNavController(), AppViewModel())
    }
}