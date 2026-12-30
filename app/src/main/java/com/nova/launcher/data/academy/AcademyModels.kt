package com.nova.launcher.data.academy
import androidx.room.*
@Entity(tableName="subjects",indices=[Index(value=["name"],unique=true)])
data class SubjectEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val name:String,val description:String="")
@Entity(tableName="concepts",foreignKeys=[ForeignKey(entity=SubjectEntity::class,parentColumns=["id"],childColumns=["subjectId"],onDelete=ForeignKey.CASCADE)],indices=[Index("subjectId")])
data class ConceptEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val subjectId:Long,val title:String,val explanation:String="",val mastery:Int=0)
@Entity(tableName="recall_cards",indices=[Index("dueAt")])
data class RecallCardEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val conceptId:Long,val prompt:String,val answer:String,val intervalDays:Int=1,val repetitions:Int=0,val dueAt:Long=0,val lastGrade:Int=-1)
@Entity(tableName="attempts")
data class AttemptEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val conceptId:Long,val response:String,val correct:Boolean,val confidence:Int,val createdAt:Long=System.currentTimeMillis())
@Entity(tableName="mistakes")
data class MistakeEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val subject:String,val description:String,val correction:String="",val resolved:Boolean=false,val createdAt:Long=System.currentTimeMillis())
