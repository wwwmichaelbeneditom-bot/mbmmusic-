package com.example.viewmodel

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Song
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class Screen {
  LOGIN,
  MAIN,
  ADMIN
}

class MusicViewModel : ViewModel() {

  private val _currentScreen = MutableStateFlow(Screen.LOGIN)
  val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

  private val _phoneNumber = MutableStateFlow("+258 ")
  val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()

  private val _isAdminLoggedIn = MutableStateFlow(false)
  val isAdminLoggedIn: StateFlow<Boolean> = _isAdminLoggedIn.asStateFlow()

  private val _adminPasswordInput = MutableStateFlow("")
  val adminPasswordInput: StateFlow<String> = _adminPasswordInput.asStateFlow()

  private val _showAdminLogin = MutableStateFlow(false)
  val showAdminLogin: StateFlow<Boolean> = _showAdminLogin.asStateFlow()

  private val _songList = MutableStateFlow(
    listOf(
      Song("1", "Niswelen'kamah", "Michael Mambo", "3:30"),
      Song("2", "Xikwembu Xa Mina", "Michael Mambo", "4:12"),
      Song("3", "Mambo Vibe Moçambique", "Michael Mambo", "3:50"),
      Song("4", "Maputo Nights", "Michael Mambo", "4:05"),
      Song("5", "Xingomana", "Michael Mambo", "3:15")
    )
  )
  val songList: StateFlow<List<Song>> = _songList.asStateFlow()

  private val _currentSongIndex = MutableStateFlow(0)
  val currentSongIndex: StateFlow<Int> = _currentSongIndex.asStateFlow()

  private val _isPlaying = MutableStateFlow(false)
  val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

  private val _currentPosition = MutableStateFlow(0) // seconds
  val currentPosition: StateFlow<Int> = _currentPosition.asStateFlow()

  private val _isSubscribed = MutableStateFlow(false)
  val isSubscribed: StateFlow<Boolean> = _isSubscribed.asStateFlow()

  private val _selectedPlan = MutableStateFlow("30 MT - 14 dias")
  val selectedPlan: StateFlow<String> = _selectedPlan.asStateFlow()

  private val _paymentMethod = MutableStateFlow("M-Pesa")
  val paymentMethod: StateFlow<String> = _paymentMethod.asStateFlow()

  private val _subscriberCount = MutableStateFlow(12)
  val subscriberCount: StateFlow<Int> = _subscriberCount.asStateFlow()

  private val _totalPayments = MutableStateFlow(720)
  val totalPayments: StateFlow<Int> = _totalPayments.asStateFlow()

  private val _newSongTitle = MutableStateFlow("")
  val newSongTitle: StateFlow<String> = _newSongTitle.asStateFlow()

  private val _newSongArtist = MutableStateFlow("Michael Mambo")
  val newSongArtist: StateFlow<String> = _newSongArtist.asStateFlow()

  private val _msgPayment = MutableStateFlow("")
  val msgPayment: StateFlow<String> = _msgPayment.asStateFlow()

  private var playJob: Job? = null

  fun updatePhoneNumber(phone: String) {
    _phoneNumber.value = phone
  }

  fun login() {
    if (_phoneNumber.value.isNotBlank()) {
      _currentScreen.value = Screen.MAIN
    }
  }

  fun toggleAdminLoginVisibility() {
    _showAdminLogin.value = !_showAdminLogin.value
  }

  fun updateAdminPassword(pass: String) {
    _adminPasswordInput.value = pass
  }

  fun loginAdmin() {
    if (_adminPasswordInput.value == "mbm123") {
      _isAdminLoggedIn.value = true
      _currentScreen.value = Screen.ADMIN
    } else {
      _msgPayment.value = "Senha incorreta! Use mbm123"
    }
  }

  fun navigateTo(screen: Screen) {
    _currentScreen.value = screen
  }

  fun selectSong(index: Int) {
    _currentSongIndex.value = index
    _currentPosition.value = 0
    _isPlaying.value = true
    startPlaybackTimer()
  }

  fun togglePlay() {
    _isPlaying.value = !_isPlaying.value
    if (_isPlaying.value) {
      startPlaybackTimer()
    } else {
      playJob?.cancel()
    }
  }

  fun pause() {
    _isPlaying.value = false
    playJob?.cancel()
  }

  private fun startPlaybackTimer() {
    playJob?.cancel()
    playJob = viewModelScope.launch {
      while (_isPlaying.value) {
        delay(1000L)
        val maxDuration = if (_isSubscribed.value) 210 else 30 // 30s preview if not subscribed
        val nextPos = _currentPosition.value + 1
        if (nextPos >= maxDuration) {
          if (!_isSubscribed.value) {
            _isPlaying.value = false
            _currentPosition.value = 30
            break
          } else {
            if (_currentPosition.value >= 210) {
              _currentPosition.value = 0
            } else {
              _currentPosition.value = nextPos
            }
          }
        } else {
          _currentPosition.value = nextPos
        }
      }
    }
  }

  fun nextSong() {
    val list = _songList.value
    if (list.isNotEmpty()) {
      val nextIdx = (_currentSongIndex.value + 1) % list.size
      selectSong(nextIdx)
    }
  }

  fun prevSong() {
    val list = _songList.value
    if (list.isNotEmpty()) {
      val prevIdx = if (_currentSongIndex.value - 1 < 0) list.size - 1 else _currentSongIndex.value - 1
      selectSong(prevIdx)
    }
  }

  fun choosePlan(plan: String) {
    _selectedPlan.value = plan
  }

  fun setPaymentMethod(method: String) {
    _paymentMethod.value = method
  }

  fun confirmWhatsApp(context: Context) {
    val phone = "258842835675"
    val text = "Olá Michael Mambo, fiz o pagamento de ${_selectedPlan.value} via ${_paymentMethod.value} para o número 84 283 5675. Por favor libere o meu acesso no MBM Music App!"
    val url = "https://api.whatsapp.com/send?phone=$phone&text=${Uri.encode(text)}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
      addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
      context.startActivity(intent)
      _msgPayment.value = "A abrir WhatsApp..."
    } catch (e: Exception) {
      _msgPayment.value = "Erro ao abrir WhatsApp. Contacte 84 283 5675."
    }
  }

  fun simulatePayment() {
    _isSubscribed.value = true
    _subscriberCount.value += 1
    _totalPayments.value += if (_selectedPlan.value.contains("60")) 60 else 30
    _msgPayment.value = "Pagamento simulado com sucesso! Acesso ilimitado liberado ✅"
  }

  fun updateNewSongTitle(title: String) {
    _newSongTitle.value = title
  }

  fun addNewSong() {
    val title = _newSongTitle.value.trim()
    if (title.isNotEmpty()) {
      val currentList = _songList.value.toMutableList()
      val newId = (currentList.size + 1).toString()
      currentList.add(Song(newId, title, _newSongArtist.value, "3:40"))
      _songList.value = currentList
      _newSongTitle.value = ""
    }
  }

  fun deleteSong(id: String) {
    val currentList = _songList.value.filter { it.id != id }
    _songList.value = currentList
  }
}
