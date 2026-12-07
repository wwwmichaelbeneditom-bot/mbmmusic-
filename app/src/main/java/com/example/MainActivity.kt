package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MainAppScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.MusicViewModel
import com.example.viewmodel.Screen

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel: MusicViewModel = viewModel()
        val currentScreen by viewModel.currentScreen.collectAsState()
        val phoneNumber by viewModel.phoneNumber.collectAsState()
        val showAdminLogin by viewModel.showAdminLogin.collectAsState()
        val adminPassword by viewModel.adminPasswordInput.collectAsState()
        val songList by viewModel.songList.collectAsState()
        val currentIndex by viewModel.currentSongIndex.collectAsState()
        val isPlaying by viewModel.isPlaying.collectAsState()
        val currentPosition by viewModel.currentPosition.collectAsState()
        val isSubscribed by viewModel.isSubscribed.collectAsState()
        val selectedPlan by viewModel.selectedPlan.collectAsState()
        val paymentMethod by viewModel.paymentMethod.collectAsState()
        val subscriberCount by viewModel.subscriberCount.collectAsState()
        val totalPayments by viewModel.totalPayments.collectAsState()
        val newSongTitle by viewModel.newSongTitle.collectAsState()
        val msgPayment by viewModel.msgPayment.collectAsState()
        val adminMsg by viewModel.msgPayment.collectAsState()

        val context = this

        when (currentScreen) {
          Screen.LOGIN -> {
            LoginScreen(
              phoneNumber = phoneNumber,
              onPhoneChange = { viewModel.updatePhoneNumber(it) },
              onLoginClick = { viewModel.login() },
              showAdminLogin = showAdminLogin,
              onToggleAdminLogin = { viewModel.toggleAdminLoginVisibility() },
              adminPassword = adminPassword,
              onAdminPasswordChange = { viewModel.updateAdminPassword(it) },
              onAdminLoginClick = { viewModel.loginAdmin() },
              adminMsg = adminMsg
            )
          }
          Screen.MAIN -> {
            MainAppScreen(
              songList = songList,
              currentIndex = currentIndex,
              isPlaying = isPlaying,
              currentPosition = currentPosition,
              isSubscribed = isSubscribed,
              selectedPlan = selectedPlan,
              paymentMethod = paymentMethod,
              msgPayment = msgPayment,
              onSelectSong = { viewModel.selectSong(it) },
              onTogglePlay = { viewModel.togglePlay() },
              onPrevSong = { viewModel.prevSong() },
              onNextSong = { viewModel.nextSong() },
              onPause = { viewModel.pause() },
              onChoosePlan = { viewModel.choosePlan(it) },
              onPaymentMethodChange = { viewModel.setPaymentMethod(it) },
              onConfirmWhatsApp = { viewModel.confirmWhatsApp(context) },
              onSimulatePayment = { viewModel.simulatePayment() },
              onNavigateAdmin = { viewModel.navigateTo(Screen.ADMIN) },
              context = context
            )
          }
          Screen.ADMIN -> {
            AdminScreen(
              subscriberCount = subscriberCount,
              totalPayments = totalPayments,
              songList = songList,
              newSongTitle = newSongTitle,
              onNewSongTitleChange = { viewModel.updateNewSongTitle(it) },
              onAddSong = { viewModel.addNewSong() },
              onDeleteSong = { viewModel.deleteSong(it) },
              onBackToMain = { viewModel.navigateTo(Screen.MAIN) }
            )
          }
        }
      }
    }
  }
}
