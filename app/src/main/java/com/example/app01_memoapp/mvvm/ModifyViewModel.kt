package com.example.app01_memoapp.mvvm


import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app01_memoapp.MemoData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ModifyViewModel @Inject constructor(val memoRepository: MemoRepository) : ViewModel(){
    val modifyMemoSubject = MutableLiveData("")
    val modifyMemoText = MutableLiveData("")

    fun selectMemo(memoIdx:Int){
        viewModelScope.launch {
            val memoData = memoRepository.selectMemo(memoIdx)
            modifyMemoSubject.value = memoData.subject
            modifyMemoText.value = memoData.text
        }
    }

    fun updateMemo(memoData: MemoData){
        viewModelScope.launch {
            memoRepository.updateMemo(memoData)
        }
    }
}