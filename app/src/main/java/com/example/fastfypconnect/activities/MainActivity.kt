package com.example.fastfypconnect.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.fastfypconnect.R
import com.example.fastfypconnect.fragments.DashboardFragment
import com.example.fastfypconnect.fragments.FavouritesFragment
import com.example.fastfypconnect.fragments.IdeasFragment
import com.example.fastfypconnect.fragments.NewsFragment
import com.example.fastfypconnect.fragments.ProposalsFragment
import com.example.fastfypconnect.fragments.SettingsFragment
import com.example.fastfypconnect.fragments.TeamsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
class MainActivity : AppCompatActivity() {

    // Student Data from LoginActivity
    private var studentName = ""
    private var studentRoll = ""
    private var studentDept = ""
    private var studentSemester = 0
    private var studentCgpa = 0.0
    private var studentEmail = ""

    override fun onCreate(savedInstanceState: Bundle?) {

        // Dark Mode Restore
        val prefs = getSharedPreferences("settings_prefs", MODE_PRIVATE)

        if (prefs.getBoolean("dark_mode", false)) {
            AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
            )
        } else {
            AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_container)

        // Receive Intent Data
        studentName = intent.getStringExtra("STUDENT_NAME") ?: "Student"
        studentRoll = intent.getStringExtra("STUDENT_ROLL") ?: ""
        studentDept = intent.getStringExtra("STUDENT_DEPT") ?: ""
        studentSemester = intent.getIntExtra("STUDENT_SEMESTER", 7)
        studentCgpa = intent.getDoubleExtra("STUDENT_CGPA", 0.0)
        studentEmail = intent.getStringExtra("STUDENT_EMAIL") ?: ""

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // First Screen
        if (savedInstanceState == null) {
            loadFragment(makeDashboardFragment())
        }

        // Bottom Navigation
        bottomNav.setOnItemSelectedListener { item ->

            val selectedFragment: Fragment = when (item.itemId) {

                R.id.nav_home -> makeDashboardFragment()

                R.id.nav_ideas -> makeIdeasFragment()

                R.id.nav_teams -> makeTeamsFragment()

                R.id.nav_proposals -> makeProposalsFragment()

                R.id.nav_news -> NewsFragment()

                R.id.nav_favourites -> FavouritesFragment()

                R.id.nav_settings -> makeSettingsFragment()

                else -> makeDashboardFragment()
            }

            loadFragment(selectedFragment)
            true
        }
    }

    // Fragment Loader
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    // Bundle Data
    private fun buildStudentBundle(): Bundle {

        val bundle = Bundle()

        bundle.putString("STUDENT_NAME", studentName)
        bundle.putString("STUDENT_ROLL", studentRoll)
        bundle.putString("STUDENT_DEPT", studentDept)
        bundle.putInt("STUDENT_SEMESTER", studentSemester)
        bundle.putDouble("STUDENT_CGPA", studentCgpa)
        bundle.putString("STUDENT_EMAIL", studentEmail)

        return bundle
    }

    private fun makeDashboardFragment(): DashboardFragment {
        val fragment = DashboardFragment()
        fragment.arguments = buildStudentBundle()
        return fragment
    }

    private fun makeIdeasFragment(): IdeasFragment {
        val fragment = IdeasFragment()
        fragment.arguments = buildStudentBundle()
        return fragment
    }

    private fun makeTeamsFragment(): TeamsFragment {
        val fragment = TeamsFragment()
        fragment.arguments = buildStudentBundle()
        return fragment
    }

    private fun makeProposalsFragment(): ProposalsFragment {
        val fragment = ProposalsFragment()
        fragment.arguments = buildStudentBundle()
        return fragment
    }

    private fun makeSettingsFragment(): SettingsFragment {
        val fragment = SettingsFragment()
        fragment.arguments = buildStudentBundle()
        return fragment
    }
}