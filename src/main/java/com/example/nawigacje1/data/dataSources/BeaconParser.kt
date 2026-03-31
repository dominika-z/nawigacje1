package com.example.nawigacje1.data.dataSources

import com.example.nawigacje1.data.dto.BeaconDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.InputStream

// Parsowanie JSON . Klasa która zmienia InputStream na List<BeaconDto>
class BeaconParser (
    private val json: Json = Json {ignoreUnknownKeys = true} //ignoreUnknownKeys ignoruje pola w json ktorych nie mam w STO
) {
    suspend fun parseFromStream(
        input: InputStream
    ):List<BeaconDto> = withContext(Dispatchers.Default){
        val text = input.bufferedReader().use {it.readText() } //czyta caly plik (np. JSON) do Stringa
        json.decodeFromString<List<BeaconDto>>(text) //zamienia JSON na listę BeaconDto
    }
}
