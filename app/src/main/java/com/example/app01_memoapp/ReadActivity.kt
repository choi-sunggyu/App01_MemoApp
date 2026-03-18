package com.example.app01_memoapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.app01_memoapp.databinding.ActivityReadBinding
import com.example.app01_memoapp.mvvm.ReadViewModel
import com.example.app01_memoapp.room.MemoDataBase
import com.example.app01_memoapp.room.MemoEntity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ReadActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReadBinding
    private var memoIdx = 0

//    @Inject
//    lateinit var memoDAO: MemoDAO

    val readViewModel: ReadViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityReadBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        readViewModel.readSubject.observe(this){
            binding.textView.text = it
        }
        readViewModel.readText.observe(this){
            binding.textView2.text = it
        }

        binding.toolbarRead.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        binding.toolbarRead.navigationIcon?.setTint(Color.WHITE)
        binding.toolbarRead.setNavigationOnClickListener {
            finish()
        }

        // 메모 번호를 받는다.
        memoIdx = intent.getIntExtra("memo_idx", 0)

        binding.toolbarRead.inflateMenu(R.menu.read_menu)
        binding.toolbarRead.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.read_menu_modify -> {
                    val modifyIntent = Intent(this@ReadActivity, ModifyActivity::class.java)
                    modifyIntent.putExtra("memo_idx", memoIdx)
                    startActivity(modifyIntent)
                    true
                }
                R.id.read_menu_delete -> {
                    MaterialAlertDialogBuilder(this)
                        .setTitle("메모 삭제")
                        .setMessage("메모를 삭제하시겠습니까?")
                        .setPositiveButton("삭제") { _, _ ->
//                            lifecycleScope.launch {
//                                // val db = MemoDataBase.getInstance(this@ReadActivity)
//                                val memoEntity = MemoEntity().apply {
//                                    memo_idx = memoIdx
//                                }
//                                // db.memoDAO().deleteMemo(memoEntity)
//
//                                memoDAO.deleteMemo(memoEntity)
//                                finish()
//                            }
                            readViewModel.deleteMemo(memoIdx)
                            finish()
                        }
                        .setNegativeButton("취소", null)
                        .show()
                    true
                }
                else -> false
            }
        }
    }

    override fun onResume() {
        super.onResume()

//        lifecycleScope.launch {
//            // 현재 메모 정보를 가져온다.
//            // val db = MemoDataBase.getInstance(this@ReadActivity)
//            // val memo = db.memoDAO().selectMemo(memoIdx)
//            val memo = memoDAO.selectMemo(memoIdx)
//
//            binding.textView.text = memo.memo_subject
//            binding.textView2.text = memo.memo_text
//        }
        readViewModel.selectMemo(memoIdx)
    }
}


//class ReadActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityReadBinding
//    private var memoIdx = 0
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        binding = ActivityReadBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        binding.toolbarRead.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
//        binding.toolbarRead.navigationIcon?.setTint(Color.WHITE)
//        binding.toolbarRead.setNavigationOnClickListener {
//            finish()
//        }
//
//        // 메모 번호를 받는다.
//        memoIdx = intent.getIntExtra("memo_idx", 0)
//
//        binding.toolbarRead.inflateMenu(R.menu.read_menu)
//        binding.toolbarRead.setOnMenuItemClickListener {
//            when (it.itemId) {
//                R.id.read_menu_modify -> {
//                    val modifyIntent = Intent(this@ReadActivity, ModifyActivity::class.java)
//                    modifyIntent.putExtra("memo_idx", memoIdx)
//                    startActivity(modifyIntent)
//                    true
//                }
//                R.id.read_menu_delete -> {
//                    MaterialAlertDialogBuilder(this)
//                        .setTitle("메모 삭제")
//                        .setMessage("메모를 삭제하시겠습니까?")
//                        .setPositiveButton("삭제") { _, _ ->
//                            lifecycleScope.launch {
//                                val db = MemoDataBase.getInstance(this@ReadActivity)
//                                val memoEntity = MemoEntity().apply {
//                                    memo_idx = memoIdx
//                                }
//                                db.memoDAO().deleteMemo(memoEntity)
//                                finish()
//                            }
//                        }
//                        .setNegativeButton("취소", null)
//                        .show()
//                    true
//                }
//                else -> false
//            }
//        }
//    }
//
//    override fun onResume() {
//        super.onResume()
//
//        lifecycleScope.launch {
//            // 현재 메모 정보를 가져온다.
//            val db = MemoDataBase.getInstance(this@ReadActivity)
//            val memo = db.memoDAO().selectMemo(memoIdx)
//
//            binding.textView.text = memo.memo_subject
//            binding.textView2.text = memo.memo_text
//        }
//    }
//}
