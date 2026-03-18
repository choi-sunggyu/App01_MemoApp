package com.example.app01_memoapp.mvvm

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app01_memoapp.MemoData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(val memoRepository: MemoRepository) : ViewModel(){
    // RecyclerView의 항목을 구성하기 위한 리스트
    val memoList = MutableLiveData(listOf<MemoData>())

    fun selectAllMemo(){
        viewModelScope.launch {
            memoList.value = memoRepository.selectAllMemo()
        }

    }
}