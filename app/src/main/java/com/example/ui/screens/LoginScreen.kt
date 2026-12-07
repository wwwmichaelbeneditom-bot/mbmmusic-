package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun LoginScreen(
  phoneNumber: String,
  onPhoneChange: (String) -> Unit,
  onLoginClick: () -> Unit,
  showAdminLogin: Boolean,
  onToggleAdminLogin: () -> Unit,
  adminPassword: String,
  onAdminPasswordChange: (String) -> Unit,
  onAdminLoginClick: () -> Unit,
  adminMsg: String
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(MbmBackground, MbmSurface)
        )
      )
      .padding(20.dp),
    contentAlignment = Alignment.Center
  ) {
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 440.dp),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = MbmSurface),
      border = BorderStroke(1.dp, MbmSurfaceBorder)
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Text(
          text = "MBM MUSIC APP",
          color = MbmGold,
          fontSize = 22.sp,
          fontWeight = FontWeight.Bold,
          letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "Michael Mambo • Moçambique",
          color = MbmLightPurple,
          fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
          text = "Bem-vindo ao MBM Music",
          color = MbmText,
          fontSize = 17.sp,
          fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = "Entra com o teu número de telefone",
          color = MbmSubText,
          fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
          value = phoneNumber,
          onValueChange = onPhoneChange,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("phone_input"),
          shape = RoundedCornerShape(10.dp),
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MbmGold,
            unfocusedBorderColor = MbmSurfaceBorder,
            focusedTextColor = MbmText,
            unfocusedTextColor = MbmText,
            cursorColor = MbmGold
          )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
          onClick = onLoginClick,
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .testTag("login_button"),
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.buttonColors(containerColor = MbmGold, contentColor = MbmBackground)
        ) {
          Text(text = "Entrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = "Vais receber um código no WhatsApp ou SMS. Para teste, usa qualquer número.",
          color = MbmSubText,
          fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextButton(
          onClick = onToggleAdminLogin,
          modifier = Modifier.testTag("toggle_admin_button")
        ) {
          Text(
            text = "Admin? Entrar no Painel Admin 🔒",
            color = MbmGold,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
          )
        }

        if (showAdminLogin) {
          Spacer(modifier = Modifier.height(12.dp))
          OutlinedTextField(
            value = adminPassword,
            onValueChange = onAdminPasswordChange,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("admin_password_input"),
            shape = RoundedCornerShape(10.dp),
            visualTransformation = PasswordVisualTransformation(),
            placeholder = { Text("Senha do Admin", color = MbmSubText) },
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = MbmPurple,
              unfocusedBorderColor = MbmSurfaceBorder,
              focusedTextColor = MbmText,
              unfocusedTextColor = MbmText,
              cursorColor = MbmPurple
            )
          )

          Spacer(modifier = Modifier.height(8.dp))

          Button(
            onClick = onAdminLoginClick,
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("admin_login_button"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MbmPurple, contentColor = Color.White)
          ) {
            Text(text = "Entrar no Painel Admin", fontSize = 15.sp, fontWeight = FontWeight.Bold)
          }

          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Senha de teste: mbm123",
            color = MbmLightPurple,
            fontSize = 11.sp
          )
          if (adminMsg.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = adminMsg, color = MbmGold, fontSize = 12.sp)
          }
        }
      }
    }
  }
}
