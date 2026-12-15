package com.misubufuru.v2rayslowdns

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(0xFF10131A.toInt())
        }

        val title = TextView(this).apply {
            text = "V2Ray SlowDNS"
            textSize = 26f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "VMess / VLESS + SlowDNS"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(0xFF9DA8BA.toInt())
            setPadding(0, 8, 0, 24)
        }
        content.addView(subtitle)

        val protocol = field("Protocol (VMess / VLESS)", "VLESS")
        val server = field("Server address", "")
        val port = field("Server port", "443")
        val uuid = field("UUID", "")
        val dns = field("SlowDNS resolver", "")
        val nameserver = field("Nameserver / NS domain", "")
        val publicKey = field("SlowDNS public key (if required)", "")

        listOf(protocol, server, port, uuid, dns, nameserver, publicKey).forEach {
            content.addView(it)
        }

        val status = TextView(this).apply {
            text = "STATUS: ENGINE NOT INSTALLED"
            textSize = 13f
            setTextColor(0xFFFFC857.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 12)
        }
        content.addView(status)

        val connect = Button(this).apply {
            text = "CONNECT"
            isEnabled = false
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Core VPN belum diintegrasikan.", Toast.LENGTH_LONG).show()
            }
        }
        content.addView(connect)

        val note = TextView(this).apply {
            text = "Starter build only. VPN connection is disabled until a compatible V2Ray core and SlowDNS tunnel engine are integrated."
            textSize = 12f
            setTextColor(0xFF9DA8BA.toInt())
            setPadding(0, 18, 0, 0)
        }
        content.addView(note)

        setContentView(ScrollView(this).apply { addView(content) })
    }

    private fun field(hintText: String, initial: String): EditText =
        EditText(this).apply {
            hint = hintText
            setHintTextColor(0xFF7D8797.toInt())
            setTextColor(0xFFFFFFFF.toInt())
            setSingleLine(true)
            setText(initial)
            textSize = 14f
        }
}
