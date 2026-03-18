package com.example.app01_memoapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.app01_memoapp.databinding.ActivityAddBinding
import com.example.app01_memoapp.mvvm.AddViewModel
import com.example.app01_memoapp.room.MemoDataBase
import com.example.app01_memoapp.room.MemoEntity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@AndroidEntryPoint
class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding

    // dao 주입
//    @Inject
//    lateinit var memoDAO: MemoDAO

    val addViewModel: AddViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbarAdd.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        binding.toolbarAdd.navigationIcon?.setTint(Color.WHITE)
        binding.toolbarAdd.setNavigationOnClickListener {
            finish()
        }

        binding.toolbarAdd.inflateMenu(R.menu.add_menu)
        binding.toolbarAdd.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.menu_save -> {
                    // 사용자가 입력한 내용을 가져온다.
                    val subject = binding.addMemoSubject.text.toString()
                    val text = binding.addMemoText.text.toString()
                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    val now = sdf.format(Date())
//
//                    lifecycleScope.launch {
//                        val memo = MemoEntity().apply {
//                            memo_subject = subject
//                            memo_text = text
//                            memo_date = now
//                        }
//
//                        // val db = MemoDataBase.getInstance(this@AddActivity)
//                        // db.memoDAO().insertMemo(memo)
//                        memoDAO.insertMemo(memo)
//
//                        finish()
//
//                    }

                    val memoData = MemoData(subject=subject, text=text, date=now)
                    addViewModel.insertMemo(memoData)
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}



//
//class AddActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityAddBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        binding = ActivityAddBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        binding.toolbarAdd.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
//        binding.toolbarAdd.navigationIcon?.setTint(Color.WHITE)
//        binding.toolbarAdd.setNavigationOnClickListener {
//            finish()
//        }
//
//        binding.toolbarAdd.inflateMenu(R.menu.add_menu)
//        binding.toolbarAdd.setOnMenuItemClickListener {
//            when (it.itemId) {
//                R.id.menu_save -> {
//                    // 사용자가 입력한 내용을 가져온다.
//                    val subject = binding.addMemoSubject.text.toString()
//                    val text = binding.addMemoText.text.toString()
//                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
//                    val now = sdf.format(Date())
//
//                    lifecycleScope.launch {
//                        val memo = MemoEntity().apply {
//                            memo_subject = subject
//                            memo_text = text
//                            memo_date = now
//                        }
//
//                        val db = MemoDataBase.getInstance(this@AddActivity)
//                        db.memoDAO().insertMemo(memo)
//
//                        finish()
//
//                    }
//                    true
//                }
//                else -> false
//            }
//        }
//    }
//}
