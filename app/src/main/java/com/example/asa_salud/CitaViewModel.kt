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

class CitaViewModel: ViewModel() {


    private val db = Firebase.firestore

    private var _listaCitas = MutableLiveData<List<Cita>>(emptyList())
    val listaCitas: LiveData<List<Cita>> = _listaCitas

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
     fun agregarCita(cita:Cita){
        cita.id = UUID.randomUUID().toString()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                db.collection("Citas").document(cita.id).set(cita).await()
                _listaCitas.postValue(_listaCitas.value?.plus(cita))
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }

     fun actualizarCita(cita: Cita){
        viewModelScope.launch(Dispatchers.IO) {
            try{
                db.collection("Citas").document(cita.id).update(cita.toMap()).await()
                _listaCitas.postValue(_listaCitas.value?.map { if(it.id == cita.id) cita else it })

            }catch (e:Exception){
                e.printStackTrace()
            }
        }

    }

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