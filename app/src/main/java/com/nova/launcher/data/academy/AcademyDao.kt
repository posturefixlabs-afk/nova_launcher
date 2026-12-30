package com.nova.launcher.data.academy
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface AcademyDao{
 @Query("SELECT * FROM subjects ORDER BY name") fun subjects():Flow<List<SubjectEntity>>
 @Insert(onConflict=OnConflictStrategy.IGNORE) suspend fun addSubject(value:SubjectEntity):Long
 @Query("SELECT * FROM concepts WHERE subjectId=:id ORDER BY title") fun concepts(id:Long):Flow<List<ConceptEntity>>
 @Insert suspend fun addConcept(value:ConceptEntity):Long
 @Query("SELECT * FROM recall_cards WHERE dueAt<=:now ORDER BY dueAt") fun dueCards(now:Long=System.currentTimeMillis()):Flow<List<RecallCardEntity>>
 @Insert suspend fun addCard(value:RecallCardEntity):Long
 @Query("UPDATE recall_cards SET intervalDays=:days,repetitions=:reps,dueAt=:due,lastGrade=:grade WHERE id=:id") suspend fun grade(id:Long,days:Int,reps:Int,due:Long,grade:Int)
 @Query("SELECT * FROM mistakes ORDER BY createdAt DESC") fun mistakes():Flow<List<MistakeEntity>>
 @Insert suspend fun addMistake(value:MistakeEntity):Long
 @Query("UPDATE mistakes SET resolved=1 WHERE id=:id") suspend fun resolve(id:Long)
 @Query("SELECT COUNT(*) FROM attempts") fun attemptCount():Flow<Int>
 @Query("SELECT COUNT(*) FROM attempts WHERE correct=1") fun correctCount():Flow<Int>
 @Insert suspend fun addAttempt(value:AttemptEntity):Long
}
