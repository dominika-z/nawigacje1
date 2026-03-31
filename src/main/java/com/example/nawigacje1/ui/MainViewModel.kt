package com.example.nawigacje1.ui

import com.example.nawigacje1.data.dataSources.BeaconDataSource
import com.example.nawigacje1.domain.model.Beacon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log
import com.example.nawigacje1.data.mappers.toDomain

//pobiera dane → mapuje → wystawia do UI jako Flow
class MainViewModel (
    private val beaconDataSource: BeaconDataSource // (..) konstruktor główny klasy o wstrzykuję źródło damych
): ViewModel() {

    companion object {
        private const val TAG = "pw.MainViewModel" // stała do logów (Log.e)

    }

    private val _beacons = MutableStateFlow<List<Beacon>>(emptyList()) // wewnętrzny mutowalny stan
    val beacons: StateFlow<List<Beacon>> = _beacons // stan publiczny, tylko do odczytu (UI obserwuje Beacons, ale nie może go zmieniać)

    fun loadBeacons() {
        viewModelScope.launch {
            val result = beaconDataSource.loadBeacons() //pobieranie danych
            result.onSuccess {beaconsDto ->
                _beacons.value = beaconsDto.map {it.toDomain()} // zapis do StateFlow, UI automatycznie dostanie update

            }.onFailure { error ->
                Log.e(TAG, "Błąd wczytywania beaconów", error) // log dla błędu
            }

        }
    }
   // private fun handleQrIdFrom
}