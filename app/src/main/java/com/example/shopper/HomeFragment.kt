package com.example.shopper

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout untuk fragment ini
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    // Fungsi ini dipanggil setelah onCreateView
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Temukan RecyclerView yang baru kita tambahkan
        val rvFeaturedProducts = view.findViewById<RecyclerView>(R.id.rv_featured_products)

        // Buat list produk (ambil 3 item pertama dari list dummy)
        val featuredList = createFeaturedList() // <-- Data sudah diubah di sini

        // Buat adapter (kita pakai ulang ProductAdapter)
        val featuredAdapter = ProductAdapter(featuredList) { product ->
            // Aksi saat item diklik (sama seperti di OrderFragment)
            // Navigasi ke Halaman Checkout
            findNavController().navigate(R.id.action_home_to_checkout)
        }

        // Atur RecyclerView
        rvFeaturedProducts.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvFeaturedProducts.adapter = featuredAdapter
    }


    override fun onResume() {
        super.onResume()
        // Ini kode untuk menghilangkan judul "Shopper" di Toolbar
        (activity as? AppCompatActivity)?.supportActionBar?.title = ""
    }

    // Di dalam HomeFragment.kt
    // --- FUNGSI INI YANG DIUBAH ---
    private fun createFeaturedList(): List<Product> {
        // Menggunakan R.drawable.nama_file_gambar
        return listOf(
            Product("Nasi Goreng Spesial", "Rp 45.000", R.drawable.nasgor),
            Product("Ayam Bakar Madu", "Rp 55.000", R.drawable.ayambakar),
            Product("Sate Ayam (10 tusuk)", "Rp 35.000", R.drawable.sate),
            Product("Sop Buntut", "Rp 75.000", R.drawable.sopbuntut)
        )
    }
}