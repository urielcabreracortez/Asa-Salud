package com.example.asa_salud

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class BuscarViewModel: ViewModel() {

    val _navigateToDetail = MutableLiveData<String>()
    val navigateToDetail: LiveData<String> = _navigateToDetail

    private val db = Firebase.firestore

    private var _listaRecom = MutableLiveData<List<Recomendacion>>(emptyList())
    val listaRecom: LiveData<List<Recomendacion>> = _listaRecom


    fun obtenerPorNombre(name : String){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Recomendaciones").whereEqualTo("nombre",name).get().await()
                val recomendacion = resultado.documents.mapNotNull { it.toObject(Recomendacion::class.java) }
                _listaRecom.postValue(recomendacion)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }

    fun atenderCita(name : String){
        _navigateToDetail.value = name
    }

    fun obtenerPorFecha(date: String){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Recomendaciones").whereEqualTo("fecha",date).get().await()
                val recomendacion = resultado.documents.mapNotNull { it.toObject(Recomendacion::class.java) }
                _listaRecom.postValue(recomendacion)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


}