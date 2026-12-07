package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Song
import com.example.ui.theme.*

@Composable
fun MainAppScreen(
  songList: List<Song>,
  currentIndex: Int,
  isPlaying: Boolean,
  currentPosition: Int,
  isSubscribed: Boolean,
  selectedPlan: String,
  paymentMethod: String,
  msgPayment: String,
  onSelectSong: (Int) -> Unit,
  onTogglePlay: () -> Unit,
  onPrevSong: () -> Unit,
  onNextSong: () -> Unit,
  onPause: () -> Unit,
  onChoosePlan: (String) -> Unit,
  onPaymentMethodChange: (String) -> Unit,
  onConfirmWhatsApp: (Context) -> Unit,
  onSimulatePayment: () -> Unit,
  onNavigateAdmin: () -> Unit,
  context: Context
) {
  Scaffold(
    topBar = {
      Surface(
        color = MbmSurface,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Text(
            text = "MBM MUSIC APP",
            color = MbmGold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
          )
          Text(
            text = "Michael Mambo • Moçambique",
            color = MbmLightPurple,
            fontSize = 12.sp
          )
        }
      }
    },
    bottomBar = {
      NavigationBar(
        containerColor = MbmSurface,
        tonalElevation = 8.dp
      ) {
        NavigationBarItem(
          selected = true,
          onClick = { },
          icon = { Icon(Icons.Default.MusicNote, contentDescription = "Músicas") },
          label = { Text("Músicas", color = MbmGold) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = MbmGold,
            indicatorColor = MbmSurfaceBorder
          )
        )
        NavigationBarItem(
          selected = false,
          onClick = { },
          icon = { Icon(Icons.Default.Payment, contentDescription = "Planos") },
          label = { Text("Planos") }
        )
        NavigationBarItem(
          selected = false,
          onClick = onNavigateAdmin,
          icon = { Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin") },
          label = { Text("Admin") },
          modifier = Modifier.testTag("nav_admin_button")
        )
      }
    },
    containerColor = MbmBackground
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Audio Player Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            val currentSong = songList.getOrNull(currentIndex) ?: Song("0", "Niswelen'kamah", "Michael Mambo")
            
            // Cover Art Box with gradient
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(
                  Brush.linearGradient(
                    colors = listOf(MbmPurple, MbmGold)
                  )
                ),
              contentAlignment = Alignment.Center
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                  text = currentSong.title,
                  color = Color.White,
                  fontSize = 24.sp,
                  fontWeight = FontWeight.Bold,
                  textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = currentSong.artist,
                  color = Color.White,
                  fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                  text = "🎵 MBM MUSIC",
                  color = MbmGold,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val maxSec = if (isSubscribed) 210 else 30
            val posFormatted = String.format("%d:%02d", currentPosition / 60, currentPosition % 60)
            val statusText = if (isSubscribed) {
              "A tocar: ${currentSong.title} • $posFormatted / 3:30 - Acesso Ilimitado"
            } else {
              "A tocar: ${currentSong.title} • $posFormatted / 0:30 - Prévia Grátis"
            }

            Text(
              text = statusText,
              color = MbmSubText,
              fontSize = 13.sp,
              textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            val progress = (currentPosition.toFloat() / maxSec.toFloat()).coerceIn(0f, 1f)
            LinearProgressIndicator(
              progress = { progress },
              modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(10.dp)),
              color = MbmGold,
              trackColor = Color.DarkGray,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Button(
                onClick = onPrevSong,
                modifier = Modifier.weight(1f).testTag("prev_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MbmPurple)
              ) {
                Text("⏮ Anterior")
              }
              Button(
                onClick = onTogglePlay,
                modifier = Modifier.weight(1f).testTag("play_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MbmGold, contentColor = MbmBackground)
              ) {
                Text(if (isPlaying) "⏸ Pausa" else "▶️ Play")
              }
              Button(
                onClick = onNextSong,
                modifier = Modifier.weight(1f).testTag("next_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MbmPurple)
              ) {
                Text("Próxima ⏭")
              }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
              onClick = onPause,
              modifier = Modifier.fillMaxWidth(),
              border = BorderStroke(1.dp, MbmGold)
            ) {
              Text("⏸ Parar", color = MbmGold)
            }

            if (!isSubscribed) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "Ouves 30 segundos grátis. Para ouvir completo, escolhe um plano abaixo.",
                color = MbmGold,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
              )
            } else {
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "✨ Acesso Ilimitado Ativo! Ouça todas as músicas na íntegra.",
                color = MbmGreen,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
              )
            }
          }
        }
      }

      // Track List Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Lista de Músicas", color = MbmGold, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Clica na música para ouvir", color = MbmSubText, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(12.dp))

            songList.forEachIndexed { index, song ->
              val isActive = index == currentIndex
              val bgCol = if (isActive) MbmSurfaceBorder else MbmBackground
              val borderCol = if (isActive) MbmGold else Color.DarkGray

              Card(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(vertical = 4.dp)
                  .clickable { onSelectSong(index) }
                  .testTag("song_item_$index"),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = bgCol),
                border = BorderStroke(1.dp, borderCol)
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Column {
                    Text(text = song.title, color = MbmText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(text = song.artist, color = MbmLightPurple, fontSize = 12.sp)
                  }
                  Text(text = song.duration, color = MbmGold, fontSize = 12.sp)
                }
              }
            }
          }
        }
      }

      // Plans Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Escolhe o Teu Plano", color = MbmGold, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              val plan1 = "30 MT - 14 dias"
              val isPlan1Selected = selectedPlan == plan1
              Card(
                modifier = Modifier
                  .weight(1f)
                  .clickable { onChoosePlan(plan1) }
                  .testTag("plan_30mt"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = if (isPlan1Selected) MbmSurfaceBorder else MbmBackground),
                border = BorderStroke(2.dp, MbmGold)
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Text(text = "30 MT", color = MbmGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(text = "14 dias", color = MbmText, fontSize = 12.sp)
                  Text(text = "Acesso ilimitado", color = MbmSubText, fontSize = 11.sp, textAlign = TextAlign.Center)
                }
              }

              val plan2 = "60 MT - 30 dias"
              val isPlan2Selected = selectedPlan == plan2
              Card(
                modifier = Modifier
                  .weight(1f)
                  .clickable { onChoosePlan(plan2) }
                  .testTag("plan_60mt"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = if (isPlan2Selected) MbmSurfaceBorder else MbmBackground),
                border = BorderStroke(2.dp, MbmGold)
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Text(text = "60 MT", color = MbmGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(text = "30 dias", color = MbmText, fontSize = 12.sp)
                  Text(text = "Acesso ilimitado", color = MbmSubText, fontSize = 11.sp, textAlign = TextAlign.Center)
                }
              }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Plano selecionado: $selectedPlan", color = MbmGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
          }
        }
      }

      // Payment Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Pagamento via:", color = MbmGold, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            // Payment Method selector dropdown / options
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              listOf("M-Pesa", "e-Mola", "BIM").forEach { method ->
                val selected = paymentMethod == method
                Button(
                  onClick = { onPaymentMethodChange(method) },
                  modifier = Modifier.weight(1f),
                  colors = ButtonDefaults.buttonColors(
                    containerColor = if (selected) MbmGold else MbmBackground,
                    contentColor = if (selected) MbmBackground else MbmText
                  ),
                  border = BorderStroke(1.dp, MbmGold)
                ) {
                  Text(method, fontSize = 13.sp)
                }
              }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
              text = "1. Faz o pagamento para 84 283 5675\n2. Depois clica em Confirmar via WhatsApp\n3. O Admin confirma e libera o teu acesso.",
              color = MbmSubText,
              fontSize = 13.sp,
              lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
              onClick = { onConfirmWhatsApp(context) },
              modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("whatsapp_button"),
              colors = ButtonDefaults.buttonColors(containerColor = MbmGreen, contentColor = Color.White),
              shape = RoundedCornerShape(10.dp)
            ) {
              Text("Confirmar via WhatsApp 📲", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
              onClick = onSimulatePayment,
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("simulate_payment_button"),
              shape = RoundedCornerShape(10.dp),
              border = BorderStroke(1.dp, MbmGold)
            ) {
              Text("Já paguei - Pedir liberação (Teste)", color = MbmGold, fontSize = 13.sp)
            }

            if (msgPayment.isNotEmpty()) {
              Spacer(modifier = Modifier.height(8.dp))
              Text(text = msgPayment, color = MbmGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      // Footer
      item {
        Box(
          modifier = Modifier.fillMaxWidth(),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "Sem download. Só ouvir dentro do app.\nMBM MUSIC APP © 2026 - Michael Mambo",
            color = MbmSubText,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            lineHeight = 16.sp
          )
        }
        Spacer(modifier = Modifier.height(40.dp))
      }
    }
  }
}
