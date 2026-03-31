package com.example.nawigacje1.data.dto

import kotlinx.serialization.Serializable

//DTO (data transfer object) - model danych używany do komunikacji z API/JSON. pola to struktura jsona
// pobieram JSON, zamieniam na beconDto, a potem mapuję na Beacon
@Serializable
data class BeaconDto (
    val id: Int,
    val uid: String,
    val name: String,
    val longitude: Double,
    val latitude: Double,
    val floorId: Int,
    val roomPlaced: Boolean,
    val nearFloorChange: Boolean,
    val txPowerToSet: Int,
    val txPower: Int?)