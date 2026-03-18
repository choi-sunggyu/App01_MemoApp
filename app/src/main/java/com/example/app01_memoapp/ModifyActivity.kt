package com.example.app01_memoapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.app01_memoapp.databinding.ActivityModifyBinding
import com.example.app01_memoapp.mvvm.ModifyViewModel
import com.example.app01_memoapp.room.MemoDataBase
import com.example.app01_memoapp.room.MemoEntity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@AndroidEntryPoint
class ModifyActivity : AppCompatActivity() {
    private lateinit var binding: ActivityModifyBinding

//    @Inject
//    lateinit var memoDAO: MemoDAO

    val modifyViewModel: ModifyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityModifyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        modifyViewModel.modifyMemoSubject.observe(this){
            binding.modifyMemoSubject.setText(it)
        }
        modifyViewModel.modifyMemoText.observe(this){
            binding.modifyMemoText.setText(it)
        }

        binding.toolbarModify.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        binding.toolbarModify.navigationIcon?.setTint(Color.WHITE)
        binding.toolbarModify.setNavigationOnClickListener {
            finish()
        }

        binding.toolbarModify.inflateMenu(R.menu.modify_menu)

        val memoIdx = intent.getIntExtra("memo_idx", 0)

        binding.toolbarModify.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.modify_done -> {
//                    lifecycleScope.launch {
//                        val subject = binding.modifyMemoSubject.text.toString()
//                        val text = binding.modifyMemoText.text.toString()
//
//                        // val db = MemoDataBase.getInstance(this@ModifyActivity)
//                        val memo = MemoEntity().apply {
//                            memo_idx = memoIdx
//                            memo_subject = subject
//                            memo_text = text
//                        }
//                        // db.memoDAO().updateMemo(memo)
//                        memoDAO.updateMemo(memo)
//                        finish()
//                    }
                    val subject = binding.modifyMemoSubject.text.toString()
                    val text = binding.modifyMemoText.text.toString()
                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    val now = sdf.format(Date())

                    val memoDate = MemoData(memoIdx, now, subject, text)
                    modifyViewModel.updateMemo(memoDate)
                    finish()

                    true
                }
                else -> false
            }
        }

//        lifecycleScope.launch {
//            // val db = MemoDataBase.getInstance(this@ModifyActivity)
//            // val memo = db.memoDAO().selectMemo(memoIdx)
//            val memo = memoDAO.selectMemo(memoIdx)
//
//            binding.modifyMemoSubject.setText(memo.memo_subject)
//            binding.modifyMemoText.setText(memo.memo_text)
//        }
        modifyViewModel.selectMemo(memoIdx)
    }
}



//
//class ModifyActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityModifyBinding
//    private var memoIdx = 0
//    private var originalDate: String? = null
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        binding = ActivityModifyBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        // binding.main 대신 binding.root를 사용하거나 XML의 root id와 맞춰야 함
//        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        binding.toolbarModify.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
//        binding.toolbarModify.navigationIcon?.setTint(Color.WHITE)
//        binding.toolbarModify.setNavigationOnClickListener {
//            finish()
//        }
//
//        binding.toolbarModify.inflateMenu(R.menu.modify_menu)
//
//        memoIdx = intent.getIntExtra("memo_idx", 0)
//
//        binding.toolbarModify.setOnMenuItemClickListener {
//            when (it.itemId) {
//                R.id.modify_done -> {
//                    lifecycleScope.launch {
//                        val subject = binding.modifyMemoSubject.text.toString()
//                        val text = binding.modifyMemoText.text.toString()
//
//                        val db = MemoDataBase.getInstance(this@ModifyActivity)
//
//                        // 기존 데이터를 유지하면서 업데이트하기 위해 새로운 객체 생성 시 날짜를 넣어줌
//                        val memo = MemoEntity().apply {
//                            memo_idx = memoIdx
//                            memo_subject = subject
//                            memo_text = text
//                            memo_date = originalDate // 기존 날짜 유지
//                        }
//                        db.memoDAO().updateMemo(memo)
//                        finish()
//                    }
//                    true
//                }
//                else -> false
//            }
//        }
//
//        // 초기 데이터 로딩
//        lifecycleScope.launch {
//            val db = MemoDataBase.getInstance(this@ModifyActivity)
//            val memo = db.memoDAO().selectMemo(memoIdx)
//
//            binding.modifyMemoSubject.setText(memo.memo_subject)
//            binding.modifyMemoText.setText(memo.memo_text)
//            originalDate = memo.memo_date // 기존 날짜 저장
//        }
//    }
//}
