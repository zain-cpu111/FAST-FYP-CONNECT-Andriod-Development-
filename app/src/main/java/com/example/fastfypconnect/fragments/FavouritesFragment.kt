package com.example.fastfypconnect.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.adapters.FavouritesAdapter
import com.example.fastfypconnect.database.FavouriteDao
import com.example.fastfypconnect.database.SearchHistoryDao
import com.example.fastfypconnect.models.FavouriteIdea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// F3: Full CRUD — Read, Update, Delete from SQLite
// F5: Search with LIKE, Sort with ORDER BY
class FavouritesFragment : Fragment() {

    private lateinit var adapter:      FavouritesAdapter
    private lateinit var favDao:       FavouriteDao
    private lateinit var historyDao:   SearchHistoryDao
    private lateinit var tvEmptyState: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_favourites, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        favDao     = FavouriteDao(requireContext())
        historyDao = SearchHistoryDao(requireContext())

        tvEmptyState = view.findViewById(R.id.tvFavEmpty)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerFavourites)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = FavouritesAdapter(
            favourites    = emptyList(),
            onDeleteClick = { fav -> confirmDelete(fav) },
            onEditClick   = { fav -> showEditDialog(fav) }
        )
        recyclerView.adapter = adapter

        // F5: Search bar using SQL LIKE
        view.findViewById<EditText>(R.id.etSearchFavourites)
            .addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    val query = s.toString().trim()
                    // F2: Save search to history table
                    if (query.isNotEmpty()) {
                        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                            historyDao.insertSearch(query)
                        }
                    }
                    loadFavourites(query)
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })

        // F5: Sort by domain using SQL ORDER BY
        view.findViewById<RadioGroup>(R.id.radioSortFavourites)
            .setOnCheckedChangeListener { _, checkedId ->
                when (checkedId) {
                    R.id.radioSortDate   -> loadFavourites()
                    R.id.radioSortDomain -> loadSortedByDomain()
                }
            }

        // Load all favourites on start
        loadFavourites()
    }

    // F3 + F5: READ — load all or search results on background thread
    private fun loadFavourites(query: String = "") {
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val list = if (query.isEmpty()) favDao.getAllFavourites()
            else favDao.searchFavourites(query)
            withContext(Dispatchers.Main) {
                adapter.updateList(list)
                tvEmptyState.visibility =
                    if (list.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    // F5: Sort by domain ORDER BY
    private fun loadSortedByDomain() {
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val list = favDao.getFavouritesSortedByDomain()
            withContext(Dispatchers.Main) {
                adapter.updateList(list)
            }
        }
    }

    // F3: DELETE with confirmation dialog
    private fun confirmDelete(fav: FavouriteIdea) {
        AlertDialog.Builder(requireContext())
            .setTitle("Remove Favourite")
            .setMessage("Remove \"${fav.title}\" from favourites?")
            .setPositiveButton("Remove") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                    favDao.deleteFavourite(fav.favId)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(requireContext(), "Removed from favourites", Toast.LENGTH_SHORT).show()
                        loadFavourites()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // F3: UPDATE — edit dialog for changing status
    private fun showEditDialog(fav: FavouriteIdea) {
        val options = arrayOf("Open", "Closed")
        AlertDialog.Builder(requireContext())
            .setTitle("Update Status for \"${fav.title}\"")
            .setItems(options) { _, which ->
                val newStatus = options[which]
                val updated   = fav.copy(status = newStatus)
                viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                    favDao.updateFavourite(updated)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(requireContext(), "Status updated to $newStatus", Toast.LENGTH_SHORT).show()
                        loadFavourites()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}