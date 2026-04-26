package com.example.fastfypconnect.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.adapters.ProposalsAdapter
import com.example.fastfypconnect.models.DataSource

class ProposalsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_proposals, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // F3: Set up RecyclerView with ProposalsAdapter
        val rv = view.findViewById<RecyclerView>(R.id.recyclerProposals)
        rv.layoutManager = LinearLayoutManager(requireContext())

        rv.adapter = ProposalsAdapter(DataSource.getProposals()) { proposal ->

            // F2: Pack the Proposal Parcelable into a Bundle
            // F4: Load ProposalDetailFragment via Fragment Transaction — no new Activity
            val detailFragment = ProposalDetailFragment().apply {
                arguments = Bundle().apply {
                    putParcelable("PROPOSAL_OBJECT", proposal)
                    // Also forward the student name so detail screen can display it
                    putString("STUDENT_NAME",
                        this@ProposalsFragment.arguments?.getString("STUDENT_NAME") ?: "")
                }
            }

            // F4: Replace current fragment — addToBackStack lets back button return here
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, detailFragment)
                .addToBackStack("proposal_detail")
                .commit()
        }
    }
}


