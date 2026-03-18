package com.example.app01_memoapp.mvvm


import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReadViewModel @Inject constructor(val memoRepository: MemoRepository) : ViewModel() {

    val readSubject = MutableLiveData("")
    val readText = MutableLiveData("")

    fun selectMemo(memoIdx:Int){
        viewModelScope.launch {
            val memoData = memoRepository.selectMemo(memoIdx)
            readSubject.value = memoData.subject
            readText.value = memoData.text
        }
    }

    fun deleteMemo(memoIdx:Int){
        viewModelScope.launch {
            memoRepository.deleteMemo(memoIdx)
        }
    }
}