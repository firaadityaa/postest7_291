package com.najwa.posttest4290

import android.R
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.najwa.posttest4290.R
import kotlin.toString

class MainActivity : AppCompatActivity() {

    private val daftarWarga: MutableList<Warga> = mutableListOf()

    private lateinit var etNamaLengkap: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var spStatusPernikahan: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var tvDaftarWarga: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        initializeViews()


        btnSimpan.setOnClickListener {
            simpanDataWarga()
        }

        btnReset.setOnClickListener {
            resetDataForm()
        }


        updateDaftarWargaView()
    }

    private fun initializeViews() {
        etNamaLengkap = findViewById(R.id.etNamaLengkap)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        spStatusPernikahan = findViewById(R.id.spStatusPernikahan)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        tvDaftarWarga = findViewById(R.id.tvDaftarWarga)
    }

    private fun simpanDataWarga() {
        val namaLengkap = etNamaLengkap.text.toString().trim()
        val nik = etNIK.text.toString().trim()
        val kabupaten = etKabupaten.text.toString().trim()
        val kecamatan = etKecamatan.text.toString().trim()
        val desa = etDesa.text.toString().trim()
        val rt = etRT.text.toString().trim()
        val rw = etRW.text.toString().trim()
        val selectedJenisKelaminId = rgJenisKelamin.checkedRadioButtonId
        val statusPernikahan = spStatusPernikahan.selectedItem.toString()

        if (namaLengkap.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || selectedJenisKelaminId == -1) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        // 1. Mendapatkan nilai Jenis Kelamin
        val jenisKelamin = findViewById<RadioButton>(selectedJenisKelaminId).text.toString()

        // 2. Buat objek Warga
        val wargaBaru = Warga(namaLengkap, nik, kabupaten, kecamatan, desa, rt, rw, jenisKelamin, statusPernikahan)

        // 3. Simpan data (tambah ke list)
        daftarWarga.add(wargaBaru)

        // 4. Reset form setelah berhasil menyimpan
        resetFormInputs()

        // 5. Update tampilan daftar warga
        updateDaftarWargaView()

        // 6. Tampilkan notifikasi "Data berhasil disimpan!" (seperti di Page 2)
        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
    }

    private fun resetFormInputs() {
        etNamaLengkap.setText("")
        etNIK.setText("")
        etKabupaten.setText("")
        etKecamatan.setText("")
        etDesa.setText("")
        etRT.setText("")
        etRW.setText("")
        rgJenisKelamin.clearCheck()
        spStatusPernikahan.setSelection(0)
    }

    private fun resetDataForm() {
        // Hapus semua data
        daftarWarga.clear()

        // Reset input form
        resetFormInputs()

        // Update tampilan daftar warga
        updateDaftarWargaView()

        // Tampilkan notifikasi "Semua data berhasil dihapus!"
        Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
    }

    private fun updateDaftarWargaView() {
        if (daftarWarga.isEmpty()) {
            tvDaftarWarga.text = "Belum ada data warga yang tersimpan."
        } else {
            val builder = StringBuilder()
            daftarWarga.forEachIndexed { index, warga ->
                builder.append("${index + 1}. ${warga.namaLengkap} ${warga.toString()}\n")

                if (index < daftarWarga.size - 1) {
                    builder.append("\n")
                }
            }
            tvDaftarWarga.text = builder.toString()
        }
    }


}