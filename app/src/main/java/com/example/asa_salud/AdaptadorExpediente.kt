package com.example.asa_salud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorExpediente (
    var listaRegistro : List<ExpedienteObj>

): RecyclerView.Adapter<AdaptadorExpediente.ViewHolder>() {

    class ViewHolder( val itemView: View) : RecyclerView.ViewHolder(itemView ){

        val cvCard: CardView = itemView.findViewById(R.id.cvRegistro)
        val txtSistolica: TextView = itemView.findViewById(R.id.txtSistolica)
        val txtDiastolica: TextView = itemView.findViewById(R.id.txtDiastolica)
        val txtFecha: TextView = itemView.findViewById(R.id.txtFecha)
        val txtHora: TextView= itemView.findViewById(R.id.txtHora)
        val txtNivel: TextView= itemView.findViewById(R.id.txtNivel)

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_rv_registro, parent, false)
        return AdaptadorExpediente.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val registro_p = listaRegistro[position]
        holder.txtSistolica.text = registro_p.sistolica
        holder.txtDiastolica.text = registro_p.diastolica
        holder.txtFecha.text = registro_p.fecha
        holder.txtHora.text=registro_p.hora
        holder.txtNivel.text =registro_p.nivel


    }

    override fun getItemCount(): Int {
        return listaRegistro.size
    }




}