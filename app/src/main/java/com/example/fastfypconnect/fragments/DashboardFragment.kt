package com.example.fastfypconnect.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.DataSource

// F4: Fragment loaded by MainActivity — receives student Bundle
class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_dashboard, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // F2/F4: Read student data from Bundle passed by MainActivity
        val name     = arguments?.getString("STUDENT_NAME")      ?: "Student"
        val roll     = arguments?.getString("STUDENT_ROLL")      ?: ""
        val dept     = arguments?.getString("STUDENT_DEPT")      ?: ""
        val semester = arguments?.getInt("STUDENT_SEMESTER", 7)  ?: 7
        val cgpa     = arguments?.getDouble("STUDENT_CGPA", 0.0) ?: 0.0

        // Bind to views
        view.findViewById<TextView>(R.id.tvStudentName).text     = name
        view.findViewById<TextView>(R.id.tvStudentRoll).text     = roll
        view.findViewById<TextView>(R.id.tvStudentDept).text     = dept
        view.findViewById<TextView>(R.id.tvSemester).text        = "Semester $semester"
        view.findViewById<TextView>(R.id.tvCgpaValue).text       = cgpa.toString()

        // Dynamic stats from DataSource
        val ideas     = DataSource.getIdeas()
        val proposals = DataSource.getProposals()
        view.findViewById<TextView>(R.id.tvStatIdeasValue).text     =
            ideas.count { it.postedBy == name }.toString()
        view.findViewById<TextView>(R.id.tvStatInvitesValue).text   = "3"
        view.findViewById<TextView>(R.id.tvStatProposalsValue).text = proposals.size.toString()
    }
}
}