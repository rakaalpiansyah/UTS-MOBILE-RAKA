package com.example.shopper

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView

class OrderFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_order, container, false)
        val rvProducts = view.findViewById<RecyclerView>(R.id.rv_products)

        val productList = createDummyList()

        val productAdapter = ProductAdapter(productList) { product ->
            findNavController().navigate(R.id.action_order_to_checkout)
        }

        rvProducts.adapter = productAdapter
        return view
    }

    private fun createDummyList(): List<Product> {
        return listOf(
            Product("Nasi Goreng Spesial", "Rp 45.000", R.drawable.nasgor),
            Product("Ayam Bakar Madu", "Rp 55.000", R.drawable.ayambakar),
            Product("Sate Ayam (10 tusuk)", "Rp 35.000", R.drawable.sate),
            Product("Sop Buntut", "Rp 75.000", R.drawable.sopbuntut),
            Product("Iga Bakar Saus BBQ", "Rp 85.000", R.drawable.igabakar),
            Product("Spaghetti Carbonara", "Rp 60.000", R.drawable.spaghetti),
            Product("Pisang Goreng Keju", "Rp 25.000", R.drawable.pisgor),
            Product("Es Kopi Susu Gula Aren", "Rp 28.000", R.drawable.kopisusu),
            Product("Jus Alpukat", "Rp 30.000", R.drawable.jus),
            Product("Air Mineral", "Rp 10.000", R.drawable.airputih)
        )
    }
}