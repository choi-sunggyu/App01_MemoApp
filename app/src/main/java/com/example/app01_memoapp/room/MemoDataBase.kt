package com.example.app01_memoapp.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

//// 만약 데이터 베이스의 버전을 변경한다면..
//val MIGRATION_1_2 = object : Migration(1, 2) {
//    override fun migrate(db: SupportSQLiteDatabase) {
//        super.migrate(db)
//        // 필요한 작업들을 해주세요
//    }
//}
//
//val MIGRATION_1_3 = object : Migration(1, 3) {
//    override fun migrate(db: SupportSQLiteDatabase) {
//        super.migrate(db)
//        // 필요한 작업들을 해주세요
//    }
//}
//
//val MIGRATION_2_3 = object : Migration(2, 3) {
//    override fun migrate(db: SupportSQLiteDatabase) {
//        super.migrate(db)
//        // 필요한 작업들을 해주세요
//    }
//}


@Database(entities = [MemoEntity::class], version = 1, exportSchema = false)
abstract class MemoDataBase : RoomDatabase(){
    // DAO
    abstract fun memoDAO(): MemoDAO

    companion object{
        @Volatile
        private var INSTANCE: MemoDataBase? = null

        // 데이터 베이스 객체를 반환하는 함수
        fun getInstance(context: Context): MemoDataBase {
            val tempInstance = INSTANCE
            if(tempInstance != null){
                return tempInstance
            }
            // 동기화 처리한다.
            synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MemoDataBase::class.java,
                    "memo_database"
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}