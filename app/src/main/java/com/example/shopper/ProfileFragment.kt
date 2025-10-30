package com.example.shopper

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout untuk fragment ini
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    // Gunakan onViewCreated untuk mengakses View setelah layout di-inflate
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Cari View
        val tvName = view.findViewById<TextView>(R.id.tv_profile_name)
        val tvEmail = view.findViewById<TextView>(R.id.tv_profile_email)
        val btnLogout = view.findViewById<Button>(R.id.btn_logout)

        // 1. Baca data dari SharedPreferences
        val sharedPref = activity?.getSharedPreferences("ShopperPref", Context.MODE_PRIVATE)

        val name = sharedPref?.getString("USER_NAME", "Tamu") // "Tamu" adalah nilai default
        val email = sharedPref?.getString("USER_EMAIL", "email@example.com") // "email@example.com" adalah nilai default

        // 2. Tampilkan data ke TextView
        tvName.text = name
        tvEmail.text = email

        // 3. Atur logika Logout
        btnLogout.setOnClickListener {
            // Hapus data dari SharedPreferences
            sharedPref?.edit()?.clear()?.apply()

            // Pindah kembali ke AuthActivity
            val intent = Intent(activity, AuthActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)

            // Selesaikan MainActivity
            activity?.finish()
        }
    }
}