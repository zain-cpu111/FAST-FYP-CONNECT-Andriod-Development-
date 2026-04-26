package com.example.fastfypconnect.fragments

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.activities.IdeaDetailActivity
import com.example.fastfypconnect.adapters.IdeasAdapter
import com.example.fastfypconnect.database.FavouriteDao
import com.example.fastfypconnect.models.DataSource
import com.example.fastfypconnect.models.FavouriteIdea
import com.example.fastfypconnect.models.FypIdea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class IdeasFragment : Fragment() {

    private lateinit var adapter:  IdeasAdapter
    private lateinit var favDao:   FavouriteDao
    private var allIdeas:          List<FypIdea> = listOf()
    private var currentDomain    = "All"
    private var currentQuery     = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_ideas, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        favDao   = FavouriteDao(requireContext())
        allIdeas = DataSource.getIdeas()

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerIdeas)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = IdeasAdapter(
            ideas            = allIdeas,
            onItemClick      = { idea ->
                val intent = Intent(requireContext(), IdeaDetailActivity::class.java).apply {
                    putExtra("IDEA_OBJECT", idea)
                }
                startActivity(intent)
            },
            onFavouriteClick = { idea ->
                // F3: INSERT into SQLite on background thread
                viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                    val alreadySaved = favDao.isFavourite(idea.id)
                    if (alreadySaved) {
                        // F3: DELETE if already saved
                        val favId = favDao.getFavIdByIdeaId(idea.id)
                        favDao.deleteFavourite(favId)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(requireContext(), "Removed from favourites", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        // F3: INSERT new favourite
                        val fav = FavouriteIdea(
                            ideaId     = idea.id,
                            title      = idea.title,
                            domain     = idea.domain,
                            supervisor = idea.supervisor,
                            slots      = "${idea.filledSlots}/${idea.teamSize}",
                            status     = idea.status
                        )
                        favDao.insertFavourite(fav)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(requireContext(), "\"${idea.title}\" saved to favourites!", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        )
        recyclerView.adapter = adapter

        // F5: Live search
        view.findViewById<EditText>(R.id.etSearchIdeas)
            .addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) { currentQuery = s.toString(); applyFilters() }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })

        view.findViewById<RadioGroup>(R.id.radioGroupDomain)
            .setOnCheckedChangeListener { _, checkedId ->
                currentDomain = when (checkedId) {
                    R.id.radioAll    -> "All"
                    R.id.radioAiMl   -> "AI / ML"
                    R.id.radioWebDev -> "Web Dev"
                    R.id.radioMobile -> "Mobile App"
                    else             -> "All"
                }
                applyFilters()
            }
    }

    private fun applyFilters() {
        val filtered = allIdeas.filter { idea ->
            val matchesDomain = currentDomain == "All" || idea.domain == currentDomain
            val matchesQuery  = currentQuery.isEmpty() ||
                    idea.title.contains(currentQuery, ignoreCase = true) ||
                    idea.supervisor.contains(currentQuery, ignoreCase = true) ||
                    idea.skills.any { it.contains(currentQuery, ignoreCase = true) }
            matchesDomain && matchesQuery
        }
        adapter.updateList(filtered)
    }
}