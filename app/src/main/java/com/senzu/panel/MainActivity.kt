package com.senzu.panel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

private val Bg = Color(0xFF0D0D12)
private val CardBg = Color(0xFF191922)
private val Pink = Color(0xFFE72C59)
private val Muted = Color(0xFF9B9BA8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("senzu_local", MODE_PRIVATE)
        setContent {
            var key by remember { mutableStateOf("") }
            var entered by remember { mutableStateOf(prefs.getBoolean("verified", false)) }
            var status by remember { mutableStateOf("") }
            var adminKey by remember { mutableStateOf(prefs.getString("admin_key", "SENZU-2026") ?: "SENZU-2026") }
            var showAdmin by remember { mutableStateOf(false) }
            var score by remember { mutableIntStateOf(0) }
            var target by remember { mutableStateOf(Offset(.5f, .5f)) }
            var shots by remember { mutableIntStateOf(0) }

            MaterialTheme(colorScheme = darkColorScheme(
                background = Bg, surface = CardBg, primary = Pink,
                onBackground = Color.White, onSurface = Color.White
            )) {
                Surface(Modifier.fillMaxSize(), color = Bg) {
                    if (!entered) {
                        Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
                            Text("SENZU PANEL", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color.White)
                            Text("PREMIUM ACCESS SYSTEM", color = Muted, fontSize = 11.sp)
                            Spacer(Modifier.height(34.dp))
                            Text("KEY VERIFICATION", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(Modifier.height(12.dp))
                            InputBox(key, { key = it }, "Enter access key")
                            Spacer(Modifier.height(14.dp))
                            ActionButton("VERIFY KEY") {
                                if (key.trim() == adminKey) {
                                    entered = true
                                    prefs.edit().putBoolean("verified", true).apply()
                                    status = "Access granted"
                                } else status = "Invalid key. Check your key and try again."
                            }
                            Spacer(Modifier.height(12.dp))
                            Text("SUBSCRIBE TO SENZU", color = Pink, fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.CenterHorizontally))
                            Text("Subscribe to the Senzu channel, then enter your access key.",
                                color = Muted, fontSize = 12.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                            if (status.isNotBlank()) Text(status, color = Pink, modifier = Modifier.padding(top = 14.dp))
                            Spacer(Modifier.height(26.dp))
                            Text("Local demo key: SENZU-2026", color = Muted, fontSize = 11.sp)
                        }
                    } else {
                        Column(Modifier.fillMaxSize().padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Column {
                                    Text("SENZU PANEL", fontSize = 25.sp, fontWeight = FontWeight.Black)
                                    Text("AIM TRAINER • STANDALONE", color = Muted, fontSize = 10.sp)
                                }
                                Text("ADMIN", color = Pink, modifier = Modifier.clickable { showAdmin = !showAdmin }.padding(8.dp))
                            }
                            Spacer(Modifier.height(16.dp))
                            if (showAdmin) {
                                Text("LOCAL KEY MANAGEMENT", fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                InputBox(adminKey, { adminKey = it }, "Set local access key")
                                Spacer(Modifier.height(8.dp))
                                ActionButton("SAVE KEY") {
                                    prefs.edit().putString("admin_key", adminKey).apply()
                                    status = "Local key saved. Re-verify after logging out."
                                }
                                Text("This is on-device demo key storage, not secure server-side authentication.",
                                    color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
                                Spacer(Modifier.height(12.dp))
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                StatCard("SCORE", score.toString(), Modifier.weight(1f))
                                StatCard("SHOTS", shots.toString(), Modifier.weight(1f))
                                StatCard("HITS", if (shots == 0) "0%" else "${score * 100 / shots.coerceAtLeast(1)}%", Modifier.weight(1f))
                            }
                            Spacer(Modifier.height(16.dp))
                            Text("AIM PRACTICE", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Tap the moving target to score. This trainer does not connect to or modify Free Fire.",
                                color = Muted, fontSize = 12.sp)
                            Spacer(Modifier.height(10.dp))
                            Box(Modifier.fillMaxWidth().weight(1f).background(CardBg, RoundedCornerShape(18.dp)).padding(8.dp)) {
                                Canvas(Modifier.fillMaxSize()) {
                                    drawCircle(Pink, radius = 24.dp.toPx(), center = Offset(target.x * size.width, target.y * size.height))
                                    drawCircle(Color.White, radius = 8.dp.toPx(), center = Offset(target.x * size.width, target.y * size.height))
                                }
                                Box(Modifier.fillMaxSize().clickable {
                                    shots++
                                    score++
                                    target = Offset(Random.nextFloat() * .78f + .11f, Random.nextFloat() * .78f + .11f)
                                })
                            }
                            Spacer(Modifier.height(12.dp))
                            ActionButton("RESET SESSION") { score = 0; shots = 0 }
                            Text(status, color = Pink, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
                            TextButton(onClick = {
                                entered = false
                                prefs.edit().putBoolean("verified", false).apply()
                            }) { Text("LOG OUT", color = Muted) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InputBox(value: String, onValue: (String) -> Unit, hint: String) {
    Box(Modifier.fillMaxWidth().background(CardBg, RoundedCornerShape(12.dp)).padding(16.dp)) {
        if (value.isEmpty()) Text(hint, color = Muted)
        BasicTextField(value, onValue, singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 14.sp))
    }
}
@Composable
private fun ActionButton(label: String, action: () -> Unit) {
    Button(onClick = action, modifier = Modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Pink), shape = RoundedCornerShape(12.dp)) {
        Text(label, fontWeight = FontWeight.Bold)
    }
}
@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(CardBg, RoundedCornerShape(12.dp)).padding(12.dp)) {
        Text(label, color = Muted, fontSize = 10.sp)
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}
