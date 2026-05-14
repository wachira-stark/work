package com.basketke.app.ui.components

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.basketke.app.data.model.Supermarket
import com.basketke.app.ui.theme.*

fun getDrawableId(context: Context, name: String): Int =
    context.resources.getIdentifier(
        name, "drawable", context.packageName
    )

@Composable
fun DrawableImage(
    drawableName: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    val context = LocalContext.current
    val id = remember(drawableName) {
        getDrawableId(context, drawableName)
    }
    if (id != 0) {
        Image(
            painter = painterResource(id = id),
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    }
}

@Composable
fun SupermarketLogo(
    supermarket: Supermarket,
    size: Dp = 48.dp,
    cornerRadius: Dp = 12.dp
) {
    DrawableImage(
        drawableName = supermarket.logoDrawable,
        contentDescription = "${supermarket.name} logo",
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(Color.White),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun InfoBanner(message: String, icon: ImageVector = Icons.Rounded.Info) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        color = GreenLight,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = GreenPrimary)
            Spacer(modifier = Modifier.width(12.dp))
            Text(message, color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun SectionHeader(title: String, actionText: String? = null, onActionClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
        if (actionText != null) {
            TextButton(onClick = onActionClick) {
                Text(actionText, color = GreenPrimary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ImagePlaceholder(width: Int, height: Int, cornerRadius: Int = 12) {
    Box(
        modifier = Modifier
            .size(width.dp, height.dp)
            .clip(RoundedCornerShape(cornerRadius.dp))
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "IMG",
            color = Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CircularPlaceholder(size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(androidx.compose.foundation.shape.CircleShape)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "IMG",
            color = Color.White,
            fontSize = (size / 4).sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = GreenPrimary)
            Text(label, fontSize = 11.sp, color = TextMuted)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComponentsPreview() {
    BasketKETheme {
        Column {
            InfoBanner("All prices are updated every 24 hours")
            SectionHeader("Popular Products", "See All")
        }
    }
}
