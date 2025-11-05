package com.example.myfirstappbp2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Data mahasiswa
        val dataList = arrayListOf(
            Mahasiswa("Fahmi", "23.12.2973"),
            Mahasiswa("Yujin", "23.12.2978"),
            Mahasiswa("Chaewon", "23.12.2983"),
            Mahasiswa("Kazuha", "23.12.2889"),
            Mahasiswa("Seolhyun", "23.12.2877")
        )

        // Inisialisasi RecyclerView
        val rv_mahasiswa: RecyclerView = findViewById(R.id.rv_mahasiswa)

        // Ubah LayoutManager ke GridLayoutManager (2 kolom)
        rv_mahasiswa.layoutManager = GridLayoutManager(this, 2)

        // Inisialisasi Adapter
        val adapter = MahasiswaAdapter(dataList)

        // Set Adapter
        rv_mahasiswa.adapter = adapter
    }
}