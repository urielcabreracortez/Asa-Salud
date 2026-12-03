package com.example.asa_salud

import android.content.Intent
import android.media.metrics.Event
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class CitasPViewModel: ViewModel() {

    val _navigateToDetail = MutableLiveData<String>()
    val navigateToDetail: LiveData<String> = _navigateToDetail

    private val db = Firebase.firestore

    private var _listaCitas = MutableLiveData<List<CitaSolicitante>>(emptyList())
    val listaCitas: LiveData<List<CitaSolicitante>> = _listaCitas


    fun obtenerCitasPendientes(name : String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("CitasSolicitantes").whereEqualTo("paciente",name).get().await()
                val citas = resultado.documents.mapNotNull { it.toObject(CitaSolicitante::class.java) }
                _listaCitas.postValue(citas)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun obtenerPendientesA(name : String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("CitasSolicitantes").whereEqualTo("apoyador",name).get().await()
                val citas = resultado.documents.mapNotNull { it.toObject(CitaSolicitante::class.java) }
                _listaCitas.postValue(citas)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun atenderCita(name : String){
        _navigateToDetail.value = name
    }
    fun actualizarCita(cita: CitaSolicitante){
        viewModelScope.launch(Dispatchers.IO) {
            try{
                db.collection("CitasSolicitantes").document(cita.id).update(cita.toMap()).await()
                _listaCitas.postValue(_listaCitas.value?.map { if(it.id == cita.id) cita else it })

            }catch (e:Exception){
                e.printStackTrace()
            }
        }

    }
}


