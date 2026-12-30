package com.nova.launcher.data.academy

import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String = "",
    val createdAtEpochMillis: Long = System.currentTimeMillis()
)

@Database(
    entities = [SubjectEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AcademyDatabase : RoomDatabase() {
    abstract fun subjectDao(): SubjectDao
}
