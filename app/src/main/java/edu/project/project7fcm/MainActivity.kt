package project.android.project7fcm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.google.firebase.messaging.FirebaseMessaging


class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivity"
    private lateinit var notificationTitleTextView: TextView
    private lateinit var notificationBodyTextView: TextView

    private val messageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val title = intent?.getStringExtra("title")
            val body = intent?.getStringExtra("body")

            title?.let {
                notificationTitleTextView.text = it
                Log.d(TAG, "Received notification title in MainActivity: $it")
            }
            body?.let {
                notificationBodyTextView.text = it
                Log.d(TAG, "Received notification body in MainActivity: $it")
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        notificationTitleTextView = findViewById(R.id.notificationTitleTextView)
        notificationBodyTextView = findViewById(R.id.notificationBodyTextView)

        // Get and log the FCM registration token
        FirebaseMessaging.getInstance().token.addOnCompleteListener {
            if (!it.isSuccessful) {
                Log.w(TAG, "Fetching FCM registration token failed", it.exception)
                return@addOnCompleteListener
            }

            // Get new FCM registration token
            val token = it.result

            // Log and toast
            Log.d(TAG, "FCM Registration Token: $token")
        }
    }

    override fun onResume() {
        super.onResume()
        LocalBroadcastManager.getInstance(this).registerReceiver(
            messageReceiver, IntentFilter("FCM_MESSAGE_RECEIVED")
        )
    }

    override fun onPause() {
        super.onPause()
        LocalBroadcastManager.getInstance(this).unregisterReceiver(messageReceiver)
    }
}

//NIM: 10122199
//NAMA: Rucita
//KELAS: PA3