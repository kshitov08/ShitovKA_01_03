package com.bignerdranch.android.zadanie_1

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import com.google.android.material.slider.Slider

class SecondFragment : Fragment(R.layout.fragment_second) {
    private var pricePerMeter = 100000.0
    private var selectedRoomType = "1. 1-о комнатная квартира"
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBackMenu = view.findViewById<LinearLayout>(R.id.btn_back_menu)
        val tvSelectedRoom = view.findViewById<TextView>(R.id.tv_selected_room)
        val sliderRooms = view.findViewById<Slider>(R.id.slider_rooms)
        val etMeter = view.findViewById<EditText>(R.id.et_meters)
        val btnCalculate = view.findViewById<AppCompatButton>(R.id.btn_calculate)
        val tvResult = view.findViewById<TextView>(R.id.tv_result)

        btnBackMenu.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        sliderRooms.addOnChangeListener { _, value, _ ->
            when (value.toInt()){
                0 -> {
                    selectedRoomType = "1. 1-о комнатная квартира"
                    pricePerMeter = 100000.0 * 1.4
                }
                1 -> {
                    selectedRoomType = "2. 2-х комнатная квартира"
                    pricePerMeter = 100000.0
                }
                2 -> {
                    selectedRoomType = "3. 3-х комнатная квартира"
                    pricePerMeter = 100000.0 * 0.8
                }
                3 -> {
                    selectedRoomType = "4. Студия"
                    pricePerMeter = 100000.0 * 1.1
                }
            }
            tvSelectedRoom.text = selectedRoomType
        }

        btnCalculate.setOnClickListener {
            val metersText = etMeter.text.toString()

            if (metersText != ""){
                val meters = Integer.parseInt(metersText)
                if (meters != null && meters > 0) {
                    val total = meters * pricePerMeter
                    val finalTotal = Math.round(total * 100.0) / 100.0
                    tvResult.text = "$finalTotal руб."

                    (activity as? MainActivity)?.replaceFragment(ThirdFragment(), addToBackStack = false)
                } else{
                    Toast.makeText(requireContext(), "Введите корректное число метров", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(requireContext(), "Пожалуйста, введите кол-во метров", Toast.LENGTH_SHORT).show()
            }
        }
    }
}