package com.example.fastfypconnect.activities

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.FypIdea
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class IdeaDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_idea_detail)

        // F2: Receive FypIdea Parcelable object sent from IdeasFragment via Intent Extra
        val idea: FypIdea? = intent.getParcelableExtra("IDEA_OBJECT")

        if (idea == null) {
            finish()
            return
        }

        supportActionBar?.title = "Idea Details"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Bind every field from the received object to the UI
        findViewById<TextView>(R.id.tvDetailTitle).text       = idea.title
        findViewById<TextView>(R.id.tvDetailDomain).text      = idea.domain
        findViewById<TextView>(R.id.tvDetailDescription).text = idea.description
        findViewById<TextView>(R.id.tvDetailSupervisor).text  = "Supervisor: ${idea.supervisor}"
        findViewById<TextView>(R.id.tvDetailSlots).text       = "Team: ${idea.filledSlots}/${idea.teamSize} members"
        findViewById<TextView>(R.id.tvDetailPostedBy).text    = "Posted by: ${idea.postedBy}"
        findViewById<TextView>(R.id.tvDetailStatus).text      = idea.status

        // Dynamically create a Chip for each skill — no hardcoded chips in XML
        val chipGroup = findViewById<ChipGroup>(R.id.chipGroupSkills)
        idea.skills.forEach { skill ->
            val chip = Chip(this).apply {
                text = skill
                isClickable = false
                setChipBackgroundColorResource(R.color.color_chip_bg)
                setTextColor(resources.getColor(R.color.color_primary, null))
            }
            chipGroup.addView(chip)
        }

        // Apply button — disabled if team is full or idea is closed
        val btnApply = findViewById<Button>(R.id.btnApplyIdea)
        if (idea.status == "Closed" || idea.filledSlots >= idea.teamSize) {
            btnApply.text      = "Team Full"
            btnApply.isEnabled = false
        }
        btnApply.setOnClickListener {
            Toast.makeText(this, "Application sent for \"${idea.title}\"!", Toast.LENGTH_SHORT).show()
            btnApply.text      = "Applied ✓"
            btnApply.isEnabled = false
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}