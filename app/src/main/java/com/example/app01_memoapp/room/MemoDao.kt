package com.example.app01_memoapp.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface MemoDAO {

    // 데이터 저장
    @Insert
    suspend fun insertMemo(memo: MemoEntity)

    // 모든 데이터를 가져온다. (모든 컬럼을 조회하도록 수정)
    @Query("select * from MemoTable order by memo_idx desc")
    suspend fun selectAllMemo() : List<MemoEntity>

    // 현재 데이터를 가져온다.
    @Query("select * from MemoTable where memo_idx = :memo_idx")
    suspend fun selectMemo(memo_idx: Int) : MemoEntity

    // Entiry 에 있는 primary key 변수가 조건절에 들어간다.
    @Update
    suspend fun updateMemo(memo: MemoEntity)

    @Delete
    suspend fun deleteMemo(memo: MemoEntity)
}
