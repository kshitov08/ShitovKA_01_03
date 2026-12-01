package com.bignerdranch.android.zadanie_1
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class LoginFragment : Fragment(R.layout.fragment_login){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val login1 = view.findViewById<EditText>(R.id.et_login)
        val password1 = view.findViewById<EditText>(R.id.et_password)
        val btnsign = view.findViewById<Button>(R.id.btn_login)

        val sharedPref = requireActivity().getSharedPreferences("", Context.MODE_PRIVATE)

        val savedLogin = sharedPref.getString("user_log", "")
        login1.setText(savedLogin)

        btnsign.setOnClickListener {
            val login2 = login1.text.toString()
            val password2 = password1.text.toString()

            if (login2 != "" && password2 != "")
            {
                sharedPref.edit()
                    .putString("user_log", login2)
                    .putString("user_pass", password2)
                    .apply()

                (activity as? MainActivity)?.replaceFragment(SecondFragment(), addToBackStack = false)
            }
            else {
                Toast.makeText(requireContext(), "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show()
            }
        }
    }
}