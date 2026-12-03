package com.example.asa_salud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorCita(
    var listaCita : List<Cita>,
    var onBorrarClick : (String) -> Unit,
    var onActualizarClick: (Cita) -> Unit
): RecyclerView.Adapter<AdaptadorCita.ViewHolder>() {

    class ViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){

                val cvCita : CardView = itemView.findViewById(R.id.cvCita)
                val tvFecha : TextView = itemView.findViewById(R.id.tvFecha)
                val tvHora : TextView = itemView.findViewById(R.id.tvHora)
                val tvNombre:TextView = itemView.findViewById(R.id.tvNombreApoyador)
                val btnBorrar : ImageView = itemView.findViewById(R.id.imgBorrar)
    }
    // aqui se crea y se visualiza el adaptador
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdaptadorCita.ViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_citas, parent,false)
        return  ViewHolder(view)
    }

    // aqui se cargan los datos
    override fun onBindViewHolder(holder: AdaptadorCita.ViewHolder, position: Int) {
        val cita = listaCita[position]
        holder.tvFecha.text = cita.fecha
        holder.tvHora.text = cita.hora
        holder.tvNombre.text = cita.nombre
        holder.btnBorrar.setOnClickListener{
            onBorrarClick(cita.id)
        }
        holder.cvCita.setOnClickListener{
            onActualizarClick(cita)
        }
    }

    override fun getItemCount(): Int {
        return listaCita.size
    }
}