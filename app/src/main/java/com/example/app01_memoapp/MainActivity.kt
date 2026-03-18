package com.example.app01_memoapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.app01_memoapp.databinding.ActivityMainBinding
import com.example.app01_memoapp.databinding.RowBinding
import com.example.app01_memoapp.mvvm.MainViewModel
import com.example.app01_memoapp.room.MemoDataBase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    // private val memoList = mutableListOf<MemoData>()
    private lateinit var adapter: MemoAdapter

//    @Inject
//    lateinit var memoDAO: MemoDAO

    // MainViewModel을 주입받는다.
    val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        // splash screen이 보이도록 한다.
        installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // MainViewModel의 memoList의 감시자
        mainViewModel.memoList.observe(this){
            val adapter = binding.recyclerViewMain.adapter as MemoAdapter
            adapter.notifyDataSetChanged()
        }

        binding.toolbarMain.inflateMenu(R.menu.main_menu)
        binding.toolbarMain.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.menu_add -> {
                    val addIntent = Intent(this@MainActivity, AddActivity::class.java)
                    startActivity(addIntent)
                    true
                }
                else -> false
            }
        }

        // RecyclerView 설정
        adapter = MemoAdapter()
        binding.recyclerViewMain.adapter = adapter
        binding.recyclerViewMain.layoutManager = LinearLayoutManager(this)

        // 구분선 추가
        val decoration = DividerItemDecoration(this, LinearLayoutManager.VERTICAL)
        binding.recyclerViewMain.addItemDecoration(decoration)
    }

    override fun onResume() {
        super.onResume()
        // 데이터를 불러와서 리스트 갱신
        loadMemoList()
    }

    private fun loadMemoList() {
//        lifecycleScope.launch {
//            memoList.clear()
//
//            // val db = MemoDataBase.getInstance(this@MainActivity)
//            // val tempMemoList = db.memoDAO().selectAllMemo()
//            val tempMemoList = memoDAO.selectAllMemo()
//
//            tempMemoList.forEach {
//                memoList.add(MemoData(it.memo_idx!!, it.memo_date!!, it.memo_subject!!))
//            }
//
//            adapter.notifyDataSetChanged()
//        }

        mainViewModel.selectAllMemo()
    }


    // RecyclerView Adapter
    inner class MemoAdapter : RecyclerView.Adapter<MemoAdapter.MemoViewHolder>() {

        inner class MemoViewHolder(private val rowBinding: RowBinding) : RecyclerView.ViewHolder(rowBinding.root) {
            fun bind(data: MemoData) {
                rowBinding.textViewRowDate.text = data.date
                rowBinding.textViewRowSubject.text = data.subject

                rowBinding.root.setOnClickListener {
                    val readIntent = Intent(this@MainActivity, ReadActivity::class.java)
                    readIntent.putExtra("memo_idx", data.idx)
                    startActivity(readIntent)
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemoViewHolder {
            val rowBinding = RowBinding.inflate(layoutInflater, parent, false)
            val viewHolder = MemoViewHolder(rowBinding)

            // 항목을 눌렀을 때의 처리는 나중에 구현 (현재는 layout params 설정 등)
            rowBinding.root.layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            return viewHolder
        }

        override fun getItemCount(): Int {
            // return memoList.size
            return mainViewModel.memoList.value?.size!!
        }

        override fun onBindViewHolder(holder: MemoViewHolder, position: Int) {
            // holder.bind(memoList[position])
            holder.bind(mainViewModel.memoList.value!![position])
        }
    }
}


//
//class MainActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityMainBinding
//    private val memoList = mutableListOf<MemoData>()
//    private lateinit var adapter: MemoAdapter
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//
//        // splash screen이 보이도록 한다.
//        installSplashScreen()
//
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        binding.toolbarMain.inflateMenu(R.menu.main_menu)
//        binding.toolbarMain.setOnMenuItemClickListener {
//            when (it.itemId) {
//                R.id.menu_add -> {
//                    val addIntent = Intent(this@MainActivity, AddActivity::class.java)
//                    startActivity(addIntent)
//                    true
//                }
//                else -> false
//            }
//        }
//
//        // RecyclerView 설정
//        adapter = MemoAdapter()
//        binding.recyclerViewMain.adapter = adapter
//        binding.recyclerViewMain.layoutManager = LinearLayoutManager(this)
//
//        // 구분선 추가
//        val decoration = DividerItemDecoration(this, LinearLayoutManager.VERTICAL)
//        binding.recyclerViewMain.addItemDecoration(decoration)
//    }
//
//    override fun onResume() {
//        super.onResume()
//        // 데이터를 불러와서 리스트 갱신
//        loadMemoList()
//    }
//
//    private fun loadMemoList() {
//        lifecycleScope.launch {
//            memoList.clear()
//
//            val db = MemoDataBase.getInstance(this@MainActivity)
//            val tempMemoList = db.memoDAO().selectAllMemo()
//
//            tempMemoList.forEach {
//                memoList.add(MemoData(it.memo_idx!!, it.memo_date!!, it.memo_subject!!))
//            }
//
//            adapter.notifyDataSetChanged()
//        }
//    }
//
//    // 데이터를 담을 클래스
//    data class MemoData(val idx: Int, val date: String, val subject: String)
//
//    // RecyclerView Adapter
//    inner class MemoAdapter : RecyclerView.Adapter<MemoAdapter.MemoViewHolder>() {
//
//        inner class MemoViewHolder(private val rowBinding: RowBinding) : RecyclerView.ViewHolder(rowBinding.root) {
//            fun bind(data: MemoData) {
//                rowBinding.textViewRowDate.text = data.date
//                rowBinding.textViewRowSubject.text = data.subject
//
//                rowBinding.root.setOnClickListener {
//                    val readIntent = Intent(this@MainActivity, ReadActivity::class.java)
//                    readIntent.putExtra("memo_idx", data.idx)
//                    startActivity(readIntent)
//                }
//            }
//        }
//
//        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemoViewHolder {
//            val rowBinding = RowBinding.inflate(layoutInflater, parent, false)
//            val viewHolder = MemoViewHolder(rowBinding)
//
//            // 항목을 눌렀을 때의 처리는 나중에 구현 (현재는 layout params 설정 등)
//            rowBinding.root.layoutParams = ViewGroup.LayoutParams(
//                ViewGroup.LayoutParams.MATCH_PARENT,
//                ViewGroup.LayoutParams.WRAP_CONTENT
//            )
//
//            return viewHolder
//        }
//
//        override fun getItemCount(): Int {
//            return memoList.size
//        }
//
//        override fun onBindViewHolder(holder: MemoViewHolder, position: Int) {
//            holder.bind(memoList[position])
//        }
//    }
//}
