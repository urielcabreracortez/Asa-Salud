package com.example.asa_salud

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.asa_salud.databinding.ListaCancionesBinding
import android.graphics.Color


class AdaptadorCanciones(val elementos:List<String>, val con: Musica) :
    RecyclerView.Adapter<AdaptadorCanciones.ViewHolder>(){

    var selected = -1

    class ViewHolder(val bind: ListaCancionesBinding): RecyclerView.ViewHolder(bind.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v =ListaCancionesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(v)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val element = elementos[position]
        with(holder.bind){
            rowNombreCancion.text = element
            if(position == selected){
                rowCancion.setBackgroundColor(Color.LTGRAY)
            }else{

                rowCancion.setBackgroundColor(Color.WHITE)
            }
            rowCancion.setOnClickListener{
                con.cancionActualIndex = position
                con.refreshSong()
                selected = position
                notifyDataSetChanged()
                //rowCancion.setBackgroundColor(Color.LTGRAY)
            }
        }
    }

    override fun getItemCount(): Int{
        return elementos.size
    }
}



