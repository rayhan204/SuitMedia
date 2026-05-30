package com.example.testsuitmedia.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.testsuitmedia.R
import com.example.testsuitmedia.data.remote.response.DataItem
import com.example.testsuitmedia.databinding.ActivityThirdBinding
import com.example.testsuitmedia.di.Injection
import com.example.testsuitmedia.ui.UserAdapter
import com.example.testsuitmedia.ui.UserViewModel
import com.example.testsuitmedia.ui.UserViewModelFactory

class ThirdActivity : AppCompatActivity() {
    private lateinit var binding: ActivityThirdBinding

    private lateinit var adapter: UserAdapter

    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory(
            Injection.provideRepository()
        )
    }

    private var currentPage = 1
    private var totalPages = 1
    private val perPage = 10

    private var isLoadingMore = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        observeViewModel()
        setupRefresh()

        viewModel.getUsers(
            page = currentPage,
            perPage = perPage
        )

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
    private fun setupRecyclerView() {

        adapter = UserAdapter { user ->

            val selectedUser =
                "${user.firstName} ${user.lastName}"

            val resultIntent = Intent().apply {
                putExtra(
                    "selected_user",
                    selectedUser
                )
            }

            setResult(
                Activity.RESULT_OK,
                resultIntent
            )

            finish()
        }

        binding.rvUsers.layoutManager =
            LinearLayoutManager(this)

        binding.rvUsers.adapter = adapter

        binding.rvUsers.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {

                override fun onScrolled(
                    recyclerView: RecyclerView,
                    dx: Int,
                    dy: Int
                ) {

                    super.onScrolled(
                        recyclerView,
                        dx,
                        dy
                    )

                    val layoutManager =
                        recyclerView.layoutManager as LinearLayoutManager

                    val lastVisible =
                        layoutManager.findLastVisibleItemPosition()

                    val totalItem =
                        layoutManager.itemCount

                    if (
                        dy > 0 &&
                        !isLoadingMore &&
                        currentPage < totalPages &&
                        lastVisible >= totalItem - 2
                    ) {

                        isLoadingMore = true
                        currentPage++

                        viewModel.getUsers(
                            currentPage,
                            perPage
                        )
                    }
                }
            }
        )
    }

    private fun setupRefresh() {

        binding.swipeRefresh.setOnRefreshListener {

            currentPage = 1
            totalPages = 1
            isLoadingMore = false

            viewModel.getUsers(
                currentPage,
                perPage
            )
        }
    }

    private fun observeViewModel() {

        viewModel.users.observe(this) { users ->

            adapter.submitList(users)

            updateUI(users)

            isLoadingMore = false
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.totalPages.observe(this) {
            totalPages = it
        }

        viewModel.isLoading.observe(this) {
            binding.progressBar.visibility =
                if (it) View.VISIBLE
                else View.GONE
        }
    }

    private fun updateUI(users: List<DataItem>) {

        val isEmpty =
            currentPage == 1 && users.isEmpty()

        binding.layoutEmpty.visibility =
            if (isEmpty) View.VISIBLE
            else View.GONE

        binding.rvUsers.visibility =
            if (isEmpty) View.GONE
            else View.VISIBLE
    }
}