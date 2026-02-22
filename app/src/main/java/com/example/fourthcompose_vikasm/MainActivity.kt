package com.example.fourthcompose_vikasm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.outlined.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SideMenuScreen()
        }
    }
}

//////////////////////////////////////////////////////////////
// DESIGN SYSTEM TOKENS
//////////////////////////////////////////////////////////////

object Spacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 16.dp
    val lg = 24.dp
}

object TypographyTokens {
    val title = TextStyle(fontSize = 20.sp)
    val body = TextStyle(fontSize = 18.sp)
    val caption = TextStyle(fontSize = 14.sp)
}

object ColorTokens {
    val background = Color.Black
    val textPrimary = Color.White
    val textSecondary = Color(0xFFB3B3B3)
    val accentPink = Color(0xFFFF6EC7)
    val accentBlue = Color(0xFF4C7DFF)
    val accentGreen = Color(0xFF4CAF50)
    val accentTeal = Color(0xFF00BCD4)
}

//////////////////////////////////////////////////////////////
// MAIN SCREEN
//////////////////////////////////////////////////////////////

@Composable
fun SideMenuScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorTokens.background)
            .padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {

        // Profile Section
        Row(verticalAlignment = Alignment.CenterVertically) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
            )

            Spacer(modifier = Modifier.width(Spacing.md))

            Column {
                Text(
                    text = "Vikas M",
                    style = TypographyTokens.title,
                    color = ColorTokens.textPrimary
                )
                Text(
                    text = "vikasm1013@gmail.com",
                    style = TypographyTokens.caption,
                    color = ColorTokens.textSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(Spacing.md))

        // Menu Items with Real Icons
        MenuItem("My Day", Icons.Outlined.Home, ColorTokens.accentTeal)
        MenuItem("Important", Icons.Outlined.Star, ColorTokens.accentPink)
        MenuItem("Planned", Icons.Outlined.DateRange, ColorTokens.accentBlue)
        MenuItem("Assigned to me", Icons.Outlined.Person, ColorTokens.accentGreen)
        MenuItem("Tasks", Icons.Outlined.List, ColorTokens.accentBlue)

        Spacer(modifier = Modifier.weight(1f))

        // Bottom Section
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Outlined.Add,
                contentDescription = "New List",
                tint = ColorTokens.textSecondary
            )

            Spacer(modifier = Modifier.width(Spacing.sm))

            Text(
                text = "New list",
                style = TypographyTokens.body,
                color = ColorTokens.textSecondary
            )
        }
    }
}

//////////////////////////////////////////////////////////////
// REUSABLE MENU ITEM
//////////////////////////////////////////////////////////////

@Composable
fun MenuItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Spacing.sm),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(Spacing.md))

        Text(
            text = title,
            style = TypographyTokens.body,
            color = ColorTokens.textPrimary
        )
    }
}

//////////////////////////////////////////////////////////////
// PREVIEW
//////////////////////////////////////////////////////////////

@Preview(showBackground = true)
@Composable
fun PreviewSideMenu() {
    SideMenuScreen()
}