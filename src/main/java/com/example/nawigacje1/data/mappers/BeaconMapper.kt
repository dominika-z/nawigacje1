package com.example.nawigacje1.data.mappers

import com.example.nawigacje1.data.dto.BeaconDto
import com.example.nawigacje1.domain.model.Beacon

//dodaję nową funkcję do klasy BeaconDto - funkcja rozszerzająca, która mapuje dane z BeaconDto na Beacon

fun BeaconDto.toDomain() = Beacon(
    uid = uid,
    name = name,
    longitude = longitude,
    latitude = latitude,
    floorId = floorId
)