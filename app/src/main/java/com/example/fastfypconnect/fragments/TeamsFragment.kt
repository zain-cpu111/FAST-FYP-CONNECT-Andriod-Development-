package com.example.fastfypconnect.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.DataSource

// F4: Teams tab fragment — receives student Bundle from MainActivity
class TeamsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_teams, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name  = arguments?.getString("STUDENT_NAME") ?: "Student"
        val ideas = DataSource.getIdeas()

        view.findViewById<TextView>(R.id.tvTeamsWelcome).text =
            "Hi $name, find a team to collaborate on your FYP!"
        view.findViewById<TextView>(R.id.tvOpenTeamsCount).text =
            ideas.count { it.status == "Open" && it.filledSlots < it.teamSize }.toString()
    }
}