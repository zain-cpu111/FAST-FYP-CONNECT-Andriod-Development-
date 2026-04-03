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
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.activities.IdeaDetailActivity
import com.example.fastfypconnect.adapters.IdeasAdapter
import com.example.fastfypconnect.models.DataSource
import com.example.fastfypconnect.models.FypIdea

// F3: RecyclerView list of FYP ideas
// F5: Live search + domain RadioGroup filter
// F2: On click, passes FypIdea Parcelable to IdeaDetailActivity
class IdeasFragment : Fragment() {

    private lateinit var adapter: IdeasAdapter
    private var allIdeas: List<FypIdea> = listOf()
    private var currentDomain = "All"
    private var currentQuery  = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_ideas, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        allIdeas = DataSource.getIdeas()

        // F3: Set up RecyclerView with custom Adapter
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerIdeas)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // F2: Parcelable FypIdea passed to IdeaDetailActivity via Intent Extra
        adapter = IdeasAdapter(allIdeas) { idea ->
            val intent = Intent(requireContext(), IdeaDetailActivity::class.java).apply {
                putExtra("IDEA_OBJECT", idea)   // FypIdea is Parcelable
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // F5: Live search — TextWatcher fires on every character typed
        view.findViewById<EditText>(R.id.etSearchIdeas)
            .addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    currentQuery = s.toString()
                    applyFilters()
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })

        // F5: Domain RadioGroup filter (L9 from Assignment 1 — now functional)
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

    // F5: Combined domain + search filter applied to the RecyclerView adapter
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