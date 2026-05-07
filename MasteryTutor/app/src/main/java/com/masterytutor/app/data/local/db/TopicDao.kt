package com.masterytutor.app.data.local.db

import androidx.room.*
import com.masterytutor.app.data.local.db.entity.TopicEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TopicDao {

    @Query("SELECT * FROM topics ORDER BY lastSessionDate DESC, createdAt DESC")
    fun getAllTopics(): Flow<List<TopicEntity>>

    @Query("SELECT * FROM topics WHERE id = :id")
    suspend fun getTopicById(id: String): TopicEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopic(topic: TopicEntity)

    @Update
    suspend fun updateTopic(topic: TopicEntity)

    @Query("DELETE FROM topics WHERE id = :id")
    suspend fun deleteTopicById(id: String)

    @Query("UPDATE topics SET lastSessionDate = :date WHERE id = :id")
    suspend fun updateLastSessionDate(id: String, date: Long)

    @Query("UPDATE topics SET progressPercent = :progress WHERE id = :id")
    suspend fun updateProgress(id: String, progress: Int)
}
