package com.example.fastfypconnect.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.Proposal

class ProposalDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_proposal_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // F2: Read the Proposal Parcelable from Bundle sent by ProposalsFragment
        val proposal: Proposal? = arguments?.getParcelable("PROPOSAL_OBJECT")
        val studentName         = arguments?.getString("STUDENT_NAME") ?: ""

        // F4: This fragment was loaded via Fragment Transaction — no Activity was created
        proposal?.let {
            view.findViewById<TextView>(R.id.tvDetailProposalId).text          = it.id
            view.findViewById<TextView>(R.id.tvDetailProposalTitle).text        = it.title
            view.findViewById<TextView>(R.id.tvDetailProposalSupervisor).text   = it.supervisor
            view.findViewById<TextView>(R.id.tvDetailProposalStatus).text       = it.status
            view.findViewById<TextView>(R.id.tvDetailProposalDate).text         = "Submitted: ${it.submittedDate}"
            view.findViewById<TextView>(R.id.tvDetailProposalDescription).text  = it.description
            view.findViewById<TextView>(R.id.tvDetailProposalStudent).text      = "Student: $studentName"
        }
    }
}