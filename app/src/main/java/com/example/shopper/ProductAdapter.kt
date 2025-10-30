package com.example.shopper

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // <-- 1. TAMBAHKAN IMPORT INI

class ProductAdapter(
    private val productList: List<Product>,
    private val onBuyClicked: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.img_product)
        val tvProductName: TextView = itemView.findViewById(R.id.tv_product_name)
        val tvProductPrice: TextView = itemView.findViewById(R.id.tv_product_price)
        val btnBuy: ImageButton = itemView.findViewById(R.id.btn_buy)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_card, parent, false)
        return ProductViewHolder(view)
    }

    override fun getItemCount(): Int = productList.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.tvProductName.text = product.name
        holder.tvProductPrice.text = product.price

        Glide.with(holder.itemView.context)
            .load(product.imageResource) // Ambil URL dari data produk
            .placeholder(R.drawable.ic_launcher_background) // Gambar saat loading
            .error(R.drawable.ic_profile) // Gambar jika gagal load
            .into(holder.imgProduct) // Masukkan ke ImageView
        // ---------------------------------

        holder.btnBuy.setOnClickListener {
            onBuyClicked(product)
        }
    }
}