package com.example.a126lttd02_act88_2415053122308

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a126lttd02_act88_2415053122308.databinding.ActivityMainBinding
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val danhSach = mutableListOf<VatTu>()
    private lateinit var adapter: VatTuAdapter
    private var maDangChon: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.edtMaQuay.setSingleLine(true)
        adapter = VatTuAdapter(danhSach, ::chonVatTu)
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter
    }

    private fun chonVatTu(ma: String){
        maDangChon = ma
        val vatTU = danhSach.firstOrNull{it.maVatTu_2308 == maDangChon}?: return
        binding.txtDangChon.text = "Đang chọn: ${vatTU.chiTiet()}"
        AlertDialog.Builder(this)
            .setTitle("chi tiết vật tư")
            .setMessage(vatTU.chiTiet())
            .setPositiveButton("Đóng",null)
            .show()
    }
}