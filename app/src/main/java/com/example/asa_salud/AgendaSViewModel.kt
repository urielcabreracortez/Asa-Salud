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
import java.util.UUID

class AgendaSViewModel: ViewModel() {

    private val db = Firebase.firestore

    private var _listaCitas = MutableLiveData<List<Cita>>(emptyList())
    val listaCitas: LiveData<List<Cita>> = _listaCitas

    val _listaCitas_s = MutableLiveData<List<CitaSolicitante>>(emptyList())

    // cuando se inicializa el VieModel nececitamos ejecutar los datos
    init {
        obtenerCitas()
    }

    fun obtenerCitas() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Citas").get().await()
                val citas = resultado.documents.mapNotNull { it.toObject(Cita::class.java) }
                _listaCitas.postValue(citas)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun agendarCita(paciente: String,cita_s: CitaSolicitante){
        //cita_s.id = paciente
        cita_s.id = UUID.randomUUID().toString()
        cita_s.paciente = paciente
        viewModelScope.launch(Dispatchers.IO) {
            try {
                db.collection("CitasSolicitantes").document(cita_s.id).set(cita_s).await()
                _listaCitas_s.postValue(_listaCitas_s.value?.plus(cita_s))
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }

    // borramos la cita de la BD para que otro usuario ya no agende ene ese mismo horario
    fun borrarCita( id:String){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                db.collection("Citas").document(id).delete().await()
                _listaCitas.postValue(_listaCitas.value?.filter { it.id != id  })
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }

}