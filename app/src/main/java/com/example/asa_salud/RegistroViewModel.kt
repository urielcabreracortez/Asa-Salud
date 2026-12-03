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

class RegistroViewModel: ViewModel() {

    private val db = Firebase.firestore

    fun enviarPaciente(paciente: Paciente){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                db.collection("Solicitantes").document(paciente.id).set(paciente).await()
                // _listaRecomendaciones.postValue(paciente.value?.plus(recomendacion))
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }






}