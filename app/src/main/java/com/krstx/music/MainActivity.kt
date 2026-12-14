package com.krstx.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101014)
private val CardColor = Color(0xFF202027)
private val Purple = Color(0xFF9B5CFF)
private val White = Color(0xFFF7F5FA)
private val Gray = Color(0xFFAAA7B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KrstxApp()
        }
    }
}

@Composable
fun KrstxApp() {
    var playing by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Главная") }
    var currentTrack by remember { mutableStateOf("Midnight Dreams") }

    val tracks = listOf(
        "Midnight Dreams",
        "Purple Sky",
        "Lost in the City",
        "Night Drive"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = CardColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(32.dp))

            Text(
                "krstx",
                color = Purple,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                "MUSIC WITHOUT LIMITS",
                color = Gray,
                fontSize = 11.sp,
                letterSpacing = 3.sp
            )

            Spacer(Modifier.height(28.dp))

            Text(
                when (selectedTab) {
                    "Поиск" -> "Поиск музыки"
                    "Медиатека" -> "Твоя медиатека"
                    else -> "Слушай своё"
                },
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(18.dp))

            if (selectedTab == "Поиск") {
                Text(
                    "Поиск композиций скоро появится",
                    color = Gray
                )
            } else if (selectedTab == "Медиатека") {
                Text(
                    "Твои любимые композиции будут здесь",
                    color = Gray
                )
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = CardColor
                    )
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("ТВОЯ МУЗЫКА", color = Purple, fontSize = 12.sp)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "Открой свой музыкальный мир",
                            color = White,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Музыка без рекламы. Всегда бесплатно.",
                            color = Gray
                        )
                    }
                }

                Spacer(Modifier.height(28.dp))

                Text(
                    "Популярное в krstx",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(tracks) { track ->
                        Card(
                            onClick = {
                                currentTrack = track
                                playing = true
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = CardColor
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(15.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("♫", color = Purple, fontSize = 26.sp)
                                Spacer(Modifier.width(15.dp))
                                Text(
                                    track,
                                    color = White,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                                Text("▶", color = Purple)
                            }
                        }
                    }
                }
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("♫", color = Purple, fontSize = 27.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(currentTrack, color = White)
                        Text(
                            "Демо-композиция",
                            color = Gray,
                            fontSize = 11.sp
                        )
                    }
                    TextButton(onClick = { playing = !playing }) {
                        Text(
                            if (playing) "Ⅱ" else "▶",
                            color = Purple,
                            fontSize = 23.sp
                        )
                    }
                }
            }

            NavigationBar(
                containerColor = Background,
                contentColor = Purple
            ) {
                listOf("Главная", "Поиск", "Медиатека").forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Text(
                                when (tab) {
                                    "Главная" -> "⌂"
                                    "Поиск" -> "⌕"
                                    else -> "♫"
                                },
                                fontSize = 22.sp
                            )
                        },
                        label = { Text(tab, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Purple,
                            selectedTextColor = Purple,
                            indicatorColor = CardColor,
                            unselectedIconColor = Gray,
                            unselectedTextColor = Gray
                        )
                    )
                }
            }
        }
    }
}
