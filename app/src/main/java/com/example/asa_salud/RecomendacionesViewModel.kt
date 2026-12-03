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
import kotlin.collections.plus

class RecomendacionesViewModel: ViewModel() {

    private val db = Firebase.firestore
   private  var _paciente = MutableLiveData< List<Paciente>> ()
    val paciente: LiveData<List<Paciente>> = _paciente


    private var _listaRecomendaciones = MutableLiveData<List<Recomendacion>>(emptyList())
    val listaRecomendaciones: LiveData<List<Recomendacion>> = _listaRecomendaciones

    fun obtenerDatosPaciente(name : String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Solicitantes").whereEqualTo("nombre",name).get().await()
                val result = resultado.documents.mapNotNull { it.toObject(Paciente::class.java) }
                val valor = result.toString()

               println("bandera amarilla en view model hay:$valor ")

                _paciente.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun obtenerDatosRecomendacion(name : String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultado = db.collection("Recomendaciones").whereEqualTo("nombre",name).get().await()
                val result = resultado.documents.mapNotNull { it.toObject(Recomendacion::class.java) }
                val valor = result.toString()

                println("bandera amarilla en view model por recomendacion hay:$valor ")

                _listaRecomendaciones.postValue(result)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun enviarRecomendacion(recomendacion: Recomendacion){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                db.collection("Recomendaciones").document(recomendacion.id).set(recomendacion).await()
               // _listaRecomendaciones.postValue(paciente.value?.plus(recomendacion))
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }



}