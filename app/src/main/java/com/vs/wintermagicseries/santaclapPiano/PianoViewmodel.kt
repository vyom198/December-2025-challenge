package com.vs.wintermagicseries.santaclapPiano

import android.app.Application
import android.media.SoundPool
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.vs.wintermagicseries.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class PianoViewModel(application: Application) : AndroidViewModel(application)
{
    private val context = application.applicationContext

    // State for the UI
    var pressedKeyId by mutableStateOf<Int?>(null)

    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(7)
        .build()

    // Map to store Raw Resource ID -> SoundPool Sound ID
    private val notesMap = mutableMapOf<Int, Int>()




        val sounds = listOf(
            R.raw.chime_sound, R.raw.jingle_bells, R.raw.mess_toy_piano,
            R.raw.sleigh_bells, R.raw.snow_step, R.raw.tiny_metallic_bell,
            R.raw.toy_piano_key
        )
      init {
          sounds.forEach { resId ->
              notesMap[resId] = soundPool.load(context, resId, 1)
          }
      }



    fun playSound(resId: Int) {
        val soundId = notesMap[resId]
        if (soundId != null) {
            // Set state to trigger animation
            pressedKeyId = resId

            // Play audio
            soundPool.play(soundId, 1f, 1f, 1, 0, 1f)

            // Reset state after 300ms (animation duration)
            viewModelScope.launch {
                delay(300)
                if (pressedKeyId == resId) {
                    pressedKeyId = null
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        soundPool.release() // Clean up memory when user leaves the app
    }
}