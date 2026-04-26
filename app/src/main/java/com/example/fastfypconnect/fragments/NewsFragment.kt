package com.example.fastfypconnect.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.adapters.NewsAdapter
import com.example.fastfypconnect.api.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// F1: Fetches tech news from HackerNews REST API using Retrofit + Coroutines
class NewsFragment : Fragment() {

    private lateinit var adapter: NewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_news, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView  = view.findViewById<RecyclerView>(R.id.recyclerNews)
        val progressBar   = view.findViewById<ProgressBar>(R.id.progressNews)
        val tvError       = view.findViewById<TextView>(R.id.tvNewsError)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = NewsAdapter(emptyList())
        recyclerView.adapter = adapter

        // F1: Fetch data on background thread using Coroutines
        fetchNews(progressBar, tvError, recyclerView)
    }

    private fun fetchNews(
        progressBar: ProgressBar,
        tvError: TextView,
        recyclerView: RecyclerView
    ) {
        // Show loading indicator
        progressBar.visibility  = View.VISIBLE
        tvError.visibility      = View.GONE
        recyclerView.visibility = View.GONE

        // F1: Network call on IO thread — never block the main/UI thread
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.apiService.getTechNews(
                    query = "android kotlin programming"
                )

                // Switch back to Main thread to update UI
                withContext(Dispatchers.Main) {
                    progressBar.visibility  = View.GONE
                    recyclerView.visibility = View.VISIBLE
                    adapter.updateArticles(response.hits)

                    if (response.hits.isEmpty()) {
                        tvError.visibility = View.VISIBLE
                        tvError.text = "No articles found"
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    tvError.visibility     = View.VISIBLE
                    tvError.text           = "Failed to load news.\nCheck your internet connection."
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}