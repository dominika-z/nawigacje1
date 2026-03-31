package com.example.nawigacje1.data.dataSources

import kotlinx.coroutines.withContext
import java.security.Provider
import com.example.nawigacje1.data.dto.BeaconDto
import kotlinx.coroutines.Dispatchers
import java.io.InputStream


// ta klasa pobiera dane i filtruje je
class BeaconDataSource (
    private val inputStreamProvider: suspend () -> InputStream,
    private val beaconParser: BeaconParser = BeaconParser()
){
    companion object {
        private const val MAIN_BUILDING_PREFIX = "GG#"
    }

    suspend fun loadBeacons(): Result<List<BeaconDto>> = runCatching { // główna funkcja - łapie błędy i zwraca Sucess albo failure
        withContext(Dispatchers.IO) { //działa na wątku do operacji IO (plik/sieć)
            inputStreamProvider().use {stream -> //Pobranie streama (otwiera stream i automatycznie go zamyka)
                val beacons = beaconParser.parseFromStream(stream) //parsowane json -> becondto
                beacons.filter{ it.name.startsWith(MAIN_BUILDING_PREFIX) } //filtruje: zostają tylko beacony z GG
            }
        }
    }
}