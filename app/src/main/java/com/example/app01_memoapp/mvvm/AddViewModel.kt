package com.example.app01_memoapp.mvvm


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app01_memoapp.MemoData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor(val memoRepository: MemoRepository) : ViewModel(){

    fun insertMemo(memo: MemoData){
        viewModelScope.launch {
            memoRepository.insertMemo(memo)
        }
    }
}