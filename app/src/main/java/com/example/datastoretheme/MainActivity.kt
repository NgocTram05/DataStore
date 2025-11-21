package com.example.datastoretheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val themeManager = remember { ThemeManager(context) }
            val currentTheme by themeManager.themeFlow.collectAsState(initial = AppTheme.Light)
            val scope = rememberCoroutineScope()

            SettingScreenFinal(
                currentTheme = currentTheme,
                onThemeSelected = { newTheme ->
                    scope.launch {
                        themeManager.saveTheme(newTheme)
                    }
                }
            )
        }
    }
}

val OptionWhite = Color(0xFFFFFFFF)
val OptionBlue = Color(0xFF64B5F6)
val OptionPink = Color(0xFFE91E63)
val OptionDark = Color(0xFF37474F)
val ApplyButtonColor = Color(0xFF2196F3)

@Composable
fun SettingScreenFinal(
    currentTheme: AppTheme,
    onThemeSelected: (AppTheme) -> Unit
) {
    val (bgColor, titleColor, subTextColor) = when (currentTheme) {
        AppTheme.Light -> Triple(Color.White, Color(0xFF2196F3), Color(0xFF90CAF9))
        AppTheme.Dark -> Triple(Color(0xFF212121), Color.White, Color.Gray)
        AppTheme.Pink -> Triple(Color(0xFFF06292), Color.White, Color(0xFFF8BBD0))
        AppTheme.Blue -> Triple(Color(0xFF64B5F6), Color.White, Color(0xFFBBDEFB))
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = bgColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Setting",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = titleColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Choosing the right theme sets the tone and personality of your app",
                fontSize = 14.sp,
                color = subTextColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ThemeColorOptionButton(
                    color = OptionWhite,
                    isSelected = currentTheme == AppTheme.Light,

                    defaultBorderColor = Color.LightGray
                ) {
                    onThemeSelected(AppTheme.Light)
                }

                ThemeColorOptionButton(
                    color = OptionBlue,
                    isSelected = currentTheme == AppTheme.Blue
                ) {
                    onThemeSelected(AppTheme.Blue)
                }

                ThemeColorOptionButton(
                    color = OptionPink,
                    isSelected = currentTheme == AppTheme.Pink
                ) {
                    onThemeSelected(AppTheme.Pink)
                }

                ThemeColorOptionButton(
                    color = OptionDark,
                    isSelected = currentTheme == AppTheme.Dark
                ) {
                    onThemeSelected(AppTheme.Dark)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = ApplyButtonColor),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .width(200.dp)
                    .height(50.dp)
            ) {
                Text("Apply", fontSize = 18.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun ThemeColorOptionButton(
    color: Color,
    isSelected: Boolean,
    defaultBorderColor: Color = Color.Transparent,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) Color(0xFF212121) else defaultBorderColor
    val borderWidth = if (isSelected) 3.dp else 1.dp

    Box(
        modifier = Modifier
            .size(width = 70.dp, height = 45.dp)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp))
            .background(color)
            .clickable { onClick() }
    )
}