package com.jarica.preciogasolina.data.network.Retrofit

import com.jarica.preciogasolina.data.network.Retrofit.response.*
import kotlinx.coroutines.*
import retrofit2.HttpException
import retrofit2.Response
import javax.inject.Inject

class MainService @Inject constructor(private val mainClient: MainClient) {

    suspend fun getProvincias(): List<Province> {
        return withContext(Dispatchers.IO) {
            val response = mainClient.getProvincias()
            response
        }
    }

    suspend fun getTownsByProvice(ID:String): List<Towns> {
        return withContext(Dispatchers.IO) {
            val response = mainClient.getTownsbyProvince(ID)
            response
        }
    }

    suspend fun getGasStationsByTowns(ID: String) : List<GasolineraPorMunicipio> {

        return withContext(Dispatchers.IO) {
            val response = mainClient.getGasStationsByTown(ID)
            response.bodyOrThrow().ListaEESSPrecio
        }
    }

    suspend fun getGasolines(): List<Gasolina> {

        return withContext(Dispatchers.IO) {
            val response = mainClient.getGasolines()
            response
        }
    }

    suspend fun getGasStationsByTownsAndGasoline(idTown: String, idGasoline: String): List<GasolineraPorGasolinaYMunicipio> {

        return withContext(Dispatchers.IO) {
            val response = mainClient.getGasStationsByTownAndGasoline(idTown,idGasoline)
            response.bodyOrThrow().ListaEESSPrecio
        }
    }


    //SI EL SERVIDOR RESPONDE CON ERROR (P.EJ. 503) body() ES NULL: SE LANZA HttpException
    //EN VEZ DE UN NullPointerException, PARA QUE EL VIEWMODEL LO TRATE COMO FALLO DE RED
    private fun <T> Response<T>.bodyOrThrow(): T =
        (if (isSuccessful) body() else null) ?: throw HttpException(this)

    suspend fun getESS(): MainResponse {
        return withContext(Dispatchers.IO) {
            val response = mainClient.getESS()
            response
        }
    }

}






