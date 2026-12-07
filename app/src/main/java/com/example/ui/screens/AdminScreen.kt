package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Song
import com.example.ui.theme.*

@Composable
fun AdminScreen(
  subscriberCount: Int,
  totalPayments: Int,
  songList: List<Song>,
  newSongTitle: String,
  onNewSongTitleChange: (String) -> Unit,
  onAddSong: () -> Unit,
  onDeleteSong: (String) -> Unit,
  onBackToMain: () -> Unit
) {
  Scaffold(
    topBar = {
      Surface(
        color = MbmSurface,
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = "Painel Admin 🔒",
            color = MbmGold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
          )
          Button(
            onClick = onBackToMain,
            colors = ButtonDefaults.buttonColors(containerColor = MbmPurple),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text("Voltar ao App", fontSize = 12.sp)
          }
        }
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
      // Stats Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Michael Mambo",
                color = MbmGold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
              )
              Surface(
                color = MbmGold,
                shape = RoundedCornerShape(20.dp)
              ) {
                Text(
                  text = "SÓ TU",
                  color = MbmBackground,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
              }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
              text = "Subscritores ativos: $subscriberCount • Pagamentos este mês: ${totalPayments} MT",
              color = MbmText,
              fontSize = 13.sp
            )
          }
        }
      }

      // Add Song Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "Adicionar Música",
              color = MbmGold,
              fontSize = 17.sp,
              fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
              value = newSongTitle,
              onValueChange = onNewSongTitleChange,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("new_song_input"),
              shape = RoundedCornerShape(10.dp),
              placeholder = { Text("Nome da música ex: Xiculungwene", color = MbmSubText) },
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MbmGold,
                unfocusedBorderColor = MbmSurfaceBorder,
                focusedTextColor = MbmText,
                unfocusedTextColor = MbmText,
                cursorColor = MbmGold
              )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
              onClick = onAddSong,
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("add_song_button"),
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = MbmGold, contentColor = MbmBackground)
            ) {
              Text("Adicionar Música", fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      // Manage Songs Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MbmSurface),
          border = BorderStroke(1.dp, MbmSurfaceBorder)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "Minha Gestão de Músicas",
              color = MbmGold,
              fontSize = 17.sp,
              fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            if (songList.isEmpty()) {
              Text(text = "Nenhuma música adicionada.", color = MbmSubText, fontSize = 13.sp)
            } else {
              songList.forEach { song ->
                Card(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                  shape = RoundedCornerShape(10.dp),
                  colors = CardDefaults.cardColors(containerColor = MbmBackground),
                  border = BorderStroke(1.dp, Color.DarkGray)
                ) {
                  Row(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Column(modifier = Modifier.weight(1f)) {
                      Text(text = song.title, color = MbmText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                      Text(text = song.artist, color = MbmLightPurple, fontSize = 12.sp)
                    }
                    TextButton(
                      onClick = { onDeleteSong(song.id) },
                      modifier = Modifier.testTag("delete_song_${song.id}")
                    ) {
                      Text("Apagar", color = Color(0xFFFF5252), fontSize = 12.sp)
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}
