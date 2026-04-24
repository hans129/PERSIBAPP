package com.example.persibapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TicketDetailActivity : AppCompatActivity() {

    private lateinit var inputUtara: EditText
    private lateinit var inputVIP: EditText
    private lateinit var txtTotal: TextView

    private val hargaUtara = 150000
    private val hargaVIP = 300000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket_detail)

        // Inisialisasi View
        val txtMatch = findViewById<TextView>(R.id.txtMatch)
        val btnBuyFinal = findViewById<Button>(R.id.btnBuyFinal)
        txtTotal = findViewById(R.id.txtTotal)

        inputUtara = findViewById(R.id.inputUtara)
        val btnPlusUtara = findViewById<Button>(R.id.btnPlusUtara)
        val btnMinusUtara = findViewById<Button>(R.id.btnMinusUtara)

        inputVIP = findViewById(R.id.inputVIP)
        val btnPlusVIP = findViewById<Button>(R.id.btnPlusVIP)
        val btnMinusVIP = findViewById<Button>(R.id.btnMinusVIP)

        // Ambil data match dari Intent
        val match = intent.getStringExtra("match")
        txtMatch.text = match

        // Setup Listener Tombol Utara
        btnPlusUtara.setOnClickListener {
            val currentVal = inputUtara.text.toString().toIntOrNull() ?: 0
            inputUtara.setText((currentVal + 1).toString())
        }
        btnMinusUtara.setOnClickListener {
            val currentVal = inputUtara.text.toString().toIntOrNull() ?: 0
            if (currentVal > 0) {
                inputUtara.setText((currentVal - 1).toString())
            }
        }

        // Setup Listener Tombol VIP
        btnPlusVIP.setOnClickListener {
            val currentVal = inputVIP.text.toString().toIntOrNull() ?: 0
            inputVIP.setText((currentVal + 1).toString())
        }
        btnMinusVIP.setOnClickListener {
            val currentVal = inputVIP.text.toString().toIntOrNull() ?: 0
            if (currentVal > 0) {
                inputVIP.setText((currentVal - 1).toString())
            }
        }

        // Auto-update Total saat angka berubah (diketik atau lewat tombol)
        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { hitungTotal() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }
        inputUtara.addTextChangedListener(watcher)
        inputVIP.addTextChangedListener(watcher)

        // Tombol Beli
        btnBuyFinal.setOnClickListener {
            val qtyUtara = inputUtara.text.toString().toIntOrNull() ?: 0
            val qtyVIP = inputVIP.text.toString().toIntOrNull() ?: 0

            if (qtyUtara == 0 && qtyVIP == 0) {
                Toast.makeText(this, "Pilih minimal 1 tiket", Toast.LENGTH_SHORT).show()
            } else {
                // Pindah ke halaman sukses
                val intent = Intent(this, SuccessActivity::class.java)
                startActivity(intent)
            }
        }

        // Hitung total di awal (Rp0)
        hitungTotal()
    }

    private fun hitungTotal() {
        val qtyUtara = inputUtara.text.toString().toIntOrNull() ?: 0
        val qtyVIP = inputVIP.text.toString().toIntOrNull() ?: 0
        val total = (qtyUtara * hargaUtara) + (qtyVIP * hargaVIP)
        txtTotal.text = "Rp $total"
    }
}