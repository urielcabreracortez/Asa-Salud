package com.example.asa_salud

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.view.LayoutInflater
import android.widget.BaseAdapter
import com.example.asa_salud.databinding.ItemLibroBinding

class AdaptadorLibros(private  val context: Context, val lista : MutableList<String>):
    BaseAdapter(){
    override fun getCount(): Int {
        return lista.size
    }

    override fun getItem(position: Int): Any {
        return position
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View? {
        val binding = ItemLibroBinding.inflate(LayoutInflater.from(parent?.context),parent,false)
        var convertView = convertView
        convertView = binding.root
        binding.rowNombreLibro.text = lista[position].toString()
        return convertView
    }
}