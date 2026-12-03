package com.example.asa_salud

import android.app.Activity
import android.app.Dialog
import android.app.TimePickerDialog
import android.content.Context
import android.os.Bundle
import android.widget.TimePicker
import androidx.fragment.app.DialogFragment
import java.util.*

class TimePickerFragment(val listener: (String) -> Unit): DialogFragment(), TimePickerDialog.OnTimeSetListener {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val calendar: Calendar = Calendar.getInstance()
        val hora: Int = calendar.get(Calendar.HOUR_OF_DAY)
        val minutos:Int = calendar.get(Calendar.MINUTE)
        val dialogo = TimePickerDialog(activity as Context, this, hora, minutos,false)
        return dialogo
    }

    override fun onTimeSet(view: TimePicker?, hourOfDay: Int, minute: Int) {
        val horaFormateada = String.format("%02d", hourOfDay)
        val minutoFormateado = String.format("%02d", minute)
        listener ("$horaFormateada:$minutoFormateado")
    }
}