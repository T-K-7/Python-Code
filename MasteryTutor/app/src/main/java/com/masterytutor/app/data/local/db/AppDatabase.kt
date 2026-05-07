package com.masterytutor.app.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.masterytutor.app.data.local.db.entity.MessageEntity
import com.masterytutor.app.data.local.db.entity.TopicEntity

@Database(
    entities = [TopicEntity::class, MessageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun topicDao(): TopicDao
    abstract fun messageDao(): MessageDao

    companion object {
        const val DATABASE_NAME = "mastery_tutor_db"
    }
}
