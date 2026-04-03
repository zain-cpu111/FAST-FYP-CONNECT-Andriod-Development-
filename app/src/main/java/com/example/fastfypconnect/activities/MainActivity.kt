package com.example.fastfypconnect.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.fastfypconnect.R
import com.example.fastfypconnect.fragments.DashboardFragment
import com.example.fastfypconnect.fragments.IdeasFragment
import com.example.fastfypconnect.fragments.ProposalsFragment
import com.example.fastfypconnect.fragments.TeamsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    // F1: Store Intent Extras received from LoginActivity
    private var studentName: String  = ""
    private var studentRoll: String  = ""
    private var studentDept: String  = ""
    private var studentSemester: Int = 0
    private var studentCgpa: Double  = 0.0
    private var studentEmail: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_container)

        // F1: Read all Intent Extras sent by LoginActivity
        studentName     = intent.getStringExtra("STUDENT_NAME")     ?: "Student"
        studentRoll     = intent.getStringExtra("STUDENT_ROLL")     ?: ""
        studentDept     = intent.getStringExtra("STUDENT_DEPT")     ?: ""
        studentSemester = intent.getIntExtra("STUDENT_SEMESTER",     7)
        studentCgpa     = intent.getDoubleExtra("STUDENT_CGPA",      0.0)
        studentEmail    = intent.getStringExtra("STUDENT_EMAIL")    ?: ""

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Load Dashboard as the first fragment on launch
        if (savedInstanceState == null) {
            loadFragment(makeDashboardFragment())
        }

        // F4: Switch fragments WITHOUT restarting the Activity
        bottomNav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.nav_home      -> makeDashboardFragment()
                R.id.nav_ideas     -> makeIdeasFragment()
                R.id.nav_teams     -> makeTeamsFragment()
                R.id.nav_proposals -> makeProposalsFragment()
                else               -> makeDashboardFragment()
            }
            loadFragment(fragment)
            true
        }
    }

    // F4: Fragment Transaction — replaces content inside fragmentContainer
    // Activity is NEVER restarted — only the fragment inside changes
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    // Build a Bundle with student data — passed to every fragment
    // Rule: NO global variables — data travels through Bundle arguments
    private fun buildStudentBundle() = Bundle().apply {
        putString("STUDENT_NAME",     studentName)
        putString("STUDENT_ROLL",     studentRoll)
        putString("STUDENT_DEPT",     studentDept)
        putInt   ("STUDENT_SEMESTER", studentSemester)
        putDouble("STUDENT_CGPA",     studentCgpa)
        putString("STUDENT_EMAIL",    studentEmail)
    }

    private fun makeDashboardFragment() = DashboardFragment().apply { arguments = buildStudentBundle() }
    private fun makeIdeasFragment()     = IdeasFragment().apply     { arguments = buildStudentBundle() }
    private fun makeTeamsFragment()     = TeamsFragment().apply     { arguments = buildStudentBundle() }
    private fun makeProposalsFragment() = ProposalsFragment().apply { arguments = buildStudentBundle() }
}