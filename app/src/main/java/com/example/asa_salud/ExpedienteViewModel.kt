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

class ExpedienteViewModel: ViewModel() {
    val _navigateToDetail = MutableLiveData<String>()
    val navigateToDetail: LiveData<String> = _navigateToDetail

    private val db = Firebase.firestore

    private var _listaRegis = MutableLiveData<List<ExpedienteObj>>(emptyList())
    val listaRegis: LiveData<List<ExpedienteObj>> = _listaRegis


    fun obtenerPorID(name: String?){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Registros").whereEqualTo("usuarioID",name).get().await()
                val registros = resultado.documents.mapNotNull { it.toObject(ExpedienteObj::class.java) }
                _listaRegis.postValue(registros)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


    }


}