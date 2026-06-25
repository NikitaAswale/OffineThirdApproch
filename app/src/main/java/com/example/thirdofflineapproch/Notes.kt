package com.example.thirdofflineapproch

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Notes (
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    val body : String
)