package com.nova.launcher.data.academy
import android.content.Context
import androidx.room.*
@Database(entities=[SubjectEntity::class,ConceptEntity::class,RecallCardEntity::class,AttemptEntity::class,MistakeEntity::class],version=2,exportSchema=true)
abstract class AcademyDatabase:RoomDatabase(){
 abstract fun dao():AcademyDao
 companion object{
 @Volatile private var db:AcademyDatabase?=null
 fun get(context:Context):AcademyDatabase=db?: synchronized(this){db?:Room.databaseBuilder(context.applicationContext,AcademyDatabase::class.java,"nova-academy.db").fallbackToDestructiveMigration().build().also{db=it}}
 }
}
