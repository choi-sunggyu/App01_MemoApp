package com.example.app01_memoapp.mvvm


import com.example.app01_memoapp.MemoData
import com.example.app01_memoapp.room.MemoDAO
import com.example.app01_memoapp.room.MemoEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MemoRepository @Inject constructor(val memoDAO: MemoDAO){

    suspend fun selectAllMemo() : List<MemoData>{
        return withContext(Dispatchers.IO){
            val memoList = mutableListOf<MemoData>()
            val tempMemoList = memoDAO.selectAllMemo()

            tempMemoList.forEach {
                memoList.add(MemoData(it.memo_idx!!, it.memo_date!!, it.memo_subject!!))
            }

            memoList
        }
    }

    suspend fun insertMemo(memo: MemoData){
        withContext(Dispatchers.IO){
            val memo = MemoEntity().apply {
                memo_subject = memo.subject
                memo_text = memo.text
                memo_date = memo.date
            }
            memoDAO.insertMemo(memo)
        }
    }

    suspend fun selectMemo(memoIdx:Int) : MemoData{

        return withContext(Dispatchers.IO){
            val memo = memoDAO.selectMemo(memoIdx)
            val memoData = MemoData(subject = memo.memo_subject!!, text = memo.memo_text!!)
            memoData
        }
    }

    suspend fun deleteMemo(memoIdx:Int){
        withContext(Dispatchers.IO){
            val memoEntity = MemoEntity().apply {
                memo_idx = memoIdx
            }
            memoDAO.deleteMemo(memoEntity)
        }
    }

    suspend fun updateMemo(memo: MemoData) {
        withContext(Dispatchers.IO) {
            val memo = MemoEntity().apply {
                memo_idx = memo.idx
                memo_subject = memo.subject
                memo_text = memo.text
                memo_date = memo.date
            }
            memoDAO.updateMemo(memo)
        }
    }
}