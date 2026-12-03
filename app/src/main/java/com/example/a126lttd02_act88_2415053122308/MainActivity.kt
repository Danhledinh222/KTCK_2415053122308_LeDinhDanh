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
    private var soThuTu = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.edtMaQuay.setSingleLine(true)
        adapter = VatTuAdapter(danhSach, ::chonVatTu)
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter
        binding.btnThem.setOnClickListener {
            themVatTu_2308()
        }
        binding.btnXuLi.setOnClickListener {
            xuLyKho_2308()
        }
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

    private fun themVatTu_2308(){
        val oTen = binding.edtTenVatTu
        val oTon = binding.edtTenTonDau
        val ten = oTen.text.toString().chuanHoaTen_2308()
        val ton = oTon.text.toString().trim().toIntOrNull()?. takeIf { it in 1..9 }
        val saiTen = ten.length !in 2..40
        oTen.error = if(saiTen) "tên phải dài từ 2-40 kí tu" else null
        oTon.error = if(ton == null) "nhập số nguyên từ 1-9" else null

        if(saiTen || ton == null)
        {
            (if(saiTen) oTen else oTon).requestFocus()
            return
        }


        val vatTu = VatTu(
            QuyTacVatTu_2308.taoMaVatTu_2308(soThuTu),
            ten,
            ton,
            ten.vietTatTen_2308(),
            QuyTacVatTu_2308.phanLoai_2308(ton)
        )

        danhSach.add(vatTu)
        soThuTu++
        adapter.notifyItemInserted(danhSach.lastIndex)
        oTen.text.clear()
        oTon.text.clear()
    }

    private fun xuLyKho_2308() {
        val soXuLi = binding.edtSoXuLy.text.toString().trim().toInt()
        val ghiChu = binding.edtGhiChu.text.toString().trim()
        if(soXuLi < 0) {
            binding.edtSoXuLy.error = "Vui lòng nhập số dương"
            return
        }
        if(ghiChu.length !in 3..40)
        {
            binding.edtGhiChu.error = "vui lòng nhập từ 3 đến 40 kí tự"
            return
        }

    }
}