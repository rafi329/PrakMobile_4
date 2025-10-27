package com.rafi.prakmobile_4

import android.R
import android.database.Cursor
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafi.prakmobile_4.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DataDiri

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DataDiri(this)

        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spStatus.adapter = adapter

        tampilkanData()

        binding.btnSimpan.setOnClickListener {
            val nama = binding.Nama.text.toString()
            val nik = binding.NIK.text.toString()
            val kab = binding.Kabupaten.text.toString()
            val kec = binding.Kecamatan.text.toString()
            val desa = binding.Desa.text.toString()
            val rt = binding.RT.text.toString()
            val rw = binding.RW.text.toString()
            val jk = if (binding.rbLaki.isChecked) "Laki-Laki" else "Perempuan"
            val status = binding.spStatus.selectedItem.toString()

            if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() || desa.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isInserted = db.insertData(nama, nik, kab, kec, desa, rt, rw, jk, status)

            if (isInserted) {
                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                tampilkanData()
                binding.Nama.text.clear()
                binding.NIK.text.clear()
                binding.Kabupaten.text.clear()
                binding.Kecamatan.text.clear()
                binding.Desa.text.clear()
                binding.RT.text.clear()
                binding.RW.text.clear()
                binding.rbLaki.isChecked = false
                binding.rbPerempuan.isChecked = false
                binding.spStatus.setSelection(0)
            } else {
                Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnReset.setOnClickListener {
            db.resetData()
            tampilkanData()
            Toast.makeText(this, "Semua data dihapus", Toast.LENGTH_SHORT).show()
        }
    }

    private fun tampilkanData() {
        val cursor: Cursor = db.getAllData()
        if (cursor.count == 0) {
            binding.tvDaftar.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
            return
        }

        val buffer = StringBuilder()
        buffer.append("Daftar Warga Negara:\n\n")
        var no = 1
        while (cursor.moveToNext()) {
            buffer.append("$no. ${cursor.getString(1)} (${cursor.getString(8)}) - ${cursor.getString(9)}\n")
            buffer.append("NIK: ${cursor.getString(2)}\n")
            buffer.append("Alamat: RT ${cursor.getString(6)}/RW ${cursor.getString(7)}, ${cursor.getString(5)}, ${cursor.getString(4)}, ${cursor.getString(3)}\n\n")
            no++
        }
        binding.tvDaftar.text = buffer.toString()
    }
}