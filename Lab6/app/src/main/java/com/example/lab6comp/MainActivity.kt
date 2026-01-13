package com.example.lab6comp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var networkReceiver: NetworkChangeReceiver
    private lateinit var switchNetworkListener: Switch
    private lateinit var tvNetworkStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        switchNetworkListener = findViewById(R.id.switchNetworkListener)
        tvNetworkStatus = findViewById(R.id.tvNetworkStatus)
        networkReceiver = NetworkChangeReceiver()

        switchNetworkListener.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                registerReceiver(networkReceiver, IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION))
            } else {
                unregisterReceiver(networkReceiver)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(networkReceiver)
    }

    inner class NetworkChangeReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val connMgr = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val networkInfo = connMgr.activeNetworkInfo
            val isConnected = networkInfo != null && networkInfo.isConnected

            if (isConnected) {
                tvNetworkStatus.text = getString(R.string.network_connected)
            } else {
                tvNetworkStatus.text = getString(R.string.network_disconnected)
            }
        }
    }
}
