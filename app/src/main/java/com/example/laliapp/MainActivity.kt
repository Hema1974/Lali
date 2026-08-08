package com.example.laliapp

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.core.content.ContextCompat
import com.example.laliapp.ui.theme.LaliAppTheme
import java.util.Locale

class MainActivity : ComponentActivity() {

    private lateinit var speechRecognizer: SpeechRecognizer
    private lateinit var speechIntent: Intent
    private lateinit var tts: TextToSpeech

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                speechRecognizer.startListening(speechIntent)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)

        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts.language = Locale("hi", "IN")
                tts.setSpeechRate(0.9f)
            }
        }

        speechIntent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                "hi-IN"
            )

            putExtra(
                RecognizerIntent.EXTRA_PARTIAL_RESULTS,
                true
            )
        }

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            speechRecognizer.startListening(speechIntent)

        } else {

            permissionLauncher.launch(
                Manifest.permission.RECORD_AUDIO
            )
        }

        setContent {

            var screen by remember {
                mutableStateOf("home")
            }

            var spokenText by remember {
                mutableStateOf("")
            }

            var isListening by remember {
                mutableStateOf(false)
            }

            speechRecognizer.setRecognitionListener(
                object : RecognitionListener {override fun onReadyForSpeech(params: Bundle?) {}

                    override fun onBeginningOfSpeech() {
                        isListening = true
                    }

                    override fun onRmsChanged(rmsdB: Float) {}

                    override fun onBufferReceived(buffer: ByteArray?) {}

                    override fun onEndOfSpeech() {
                        isListening = false
                    }

                    override fun onError(error: Int) {

                        isListening = false

                        Handler(Looper.getMainLooper()).postDelayed({

                            speechRecognizer.startListening(speechIntent)

                        }, 1000)
                    }

                    override fun onResults(results: Bundle?) {

                        val text = results
                            ?.getStringArrayList(
                                SpeechRecognizer.RESULTS_RECOGNITION
                            )
                            ?.get(0)
                            ?: ""

                        println("Recognized : $text")

                        isListening = false

                        // ---------------- HOME ----------------

                        if (screen == "home") {

                            spokenText = text

                            screen = "confirm"

                            tts.speak(
                                "आपने कहा $text. क्या मैं यह ऑर्डर करूँ?",
                                TextToSpeech.QUEUE_FLUSH,
                                null,
                                "confirm"
                            )

                            tts.setOnUtteranceProgressListener(
                                object : UtteranceProgressListener() {

                                    override fun onStart(utteranceId: String?) {}

                                    override fun onDone(utteranceId: String?) {

                                        Handler(Looper.getMainLooper()).post {

                                            speechRecognizer.startListening(speechIntent)

                                        }
                                    }

                                    override fun onError(utteranceId: String?) {}
                                }
                            )
                        }

                        // ---------------- CONFIRM ----------------

                        else if (screen == "confirm") {

                            if (
                                text.contains("हाँ") ||
                                text.contains("हां") ||
                                text.contains("सही है") ||
                                text.contains("ठीक है")
                            ) {

                                tts.speak(
                                    "ठीक है। आपका ऑर्डर किया जा रहा है।",
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    "prepare"
                                )

                                Handler(Looper.getMainLooper()).postDelayed({

                                    screen = "preparing"

                                }, 2500)

                            } else {

                                tts.speak(
                                    "कृपया हाँ या नहीं बोलिए।",
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    "retry"
                                )

                                Handler(Looper.getMainLooper()).postDelayed({

                                    speechRecognizer.startListening(speechIntent)

                                }, 2500)
                            }
                        }
                        // ---------------- PREPARING ----------------

                        else if (screen == "preparing") {

                            if (
                                text.contains("ऑर्डर") ||
                                text.contains("कहाँ") ||
                                text.contains("कहां") ||
                                text.contains("स्टेटस") ||
                                text.contains("पहुँचा") ||
                                text.contains("पहुंचा")
                            ) {

                                screen = "delivery"

                            } else {

                                tts.speak(
                                    "अगर आप ऑर्डर की स्थिति जानना चाहते हैं, तो बोलिए हमारा ऑर्डर कहाँ पहुँचा।",
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    "prepareRetry"
                                )

                                Handler(Looper.getMainLooper()).postDelayed({

                                    speechRecognizer.startListening(speechIntent)

                                }, 5000)
                            }
                        }

                        // ---------------- DELIVERY ----------------

                        else if (screen == "delivery") {

                            if (
                                text.contains("हाँ") ||
                                text.contains("हां") ||
                                text.contains("सही है") ||
                                text.contains("ठीक है")
                            ) {

                                screen = "feedback"

                            } else {

                                tts.speak(
                                    "यदि आप संतुष्ट हैं तो हाँ बोलिए।",
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    "deliveryRetry"
                                )

                                Handler(Looper.getMainLooper()).postDelayed({

                                    speechRecognizer.startListening(speechIntent)

                                }, 4000)
                            }
                        }
                        }override fun onPartialResults(partialResults: Bundle?) {}

                        override fun onEvent(
                            eventType: Int,
                            params: Bundle?
                        ) {}
                }
            )
                    LaliAppTheme {

                        when (screen) {

                            "home" -> HomeScreen(
                                isListening = isListening,
                                onMicClick = { }
                            )

                            "confirm" -> ConfirmScreen(
                                spokenText = spokenText
                            )

                            "preparing" -> PreparingScreen(
                                onBack = {
                                    screen = "confirm"
                                }
                            )

                            "delivery" -> DeliveryStatusScreen(
                                onBack = {
                                    screen = "preparing"
                                },
                                onFinished = {

                                    tts.speak(
                                        "स्वीकार हो गया। चेक हो गया। डिलिवर हो गया। यदि आप संतुष्ट हैं तो हाँ बोलिए।",
                                        TextToSpeech.QUEUE_FLUSH,
                                        null,
                                        "delivery"
                                    )

                                    Handler(Looper.getMainLooper()).postDelayed({

                                        speechRecognizer.startListening(speechIntent)

                                    }, 7000)
                                }
                            )

                            "feedback" -> FeedbackScreen()
                        }
                    }
                }
        }

        override fun onDestroy() {
            super.onDestroy()

            if (::speechRecognizer.isInitialized) {
                speechRecognizer.destroy()
            }

            if (::tts.isInitialized) {
                tts.stop()
                tts.shutdown()
            }
        }
    }