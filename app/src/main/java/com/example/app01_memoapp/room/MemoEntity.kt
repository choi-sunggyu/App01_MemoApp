package com.example.app01_memoapp.room

import androidx.room.Entity
import androidx.room.PrimaryKey

// 테이블의 이름
@Entity(tableName = "MemoTable")
class MemoEntity {
    // PK 컬럼, auto increment도 설정한다.
    @PrimaryKey(autoGenerate = true)
    var memo_idx: Int? = null
    var memo_subject: String? = null
    var memo_text: String? = null
    var memo_date: String? = null
}