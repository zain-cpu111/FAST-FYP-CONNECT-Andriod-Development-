package com.example.fastfypconnect.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.Proposal

class ProposalsAdapter(
    private val proposals: List<Proposal>,
    private val onItemClick: (Proposal) -> Unit
) : RecyclerView.Adapter<ProposalsAdapter.ProposalViewHolder>() {

    // F3: ViewHolder caches all 5 view references for this row
    class ProposalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvId:         TextView = itemView.findViewById(R.id.tvProposalId)
        val tvTitle:      TextView = itemView.findViewById(R.id.tvProposalTitle)
        val tvSupervisor: TextView = itemView.findViewById(R.id.tvProposalSupervisor)
        val tvStatus:     TextView = itemView.findViewById(R.id.tvProposalStatus)
        val tvDate:       TextView = itemView.findViewById(R.id.tvProposalDate)
    }

    // F3: Inflate item_proposal_row.xml for each row
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProposalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_proposal_row, parent, false)
        return ProposalViewHolder(view)
    }

    // F3: Bind Proposal data to views
    override fun onBindViewHolder(holder: ProposalViewHolder, position: Int) {
        val p = proposals[position]

        holder.tvId.text         = p.id
        holder.tvTitle.text      = p.title
        holder.tvSupervisor.text = p.supervisor
        holder.tvStatus.text     = p.status
        holder.tvDate.text       = p.submittedDate

        // Three different badge colours for three different statuses
        val bg = when (p.status) {
            "Approved" -> R.drawable.bg_status_approved
            "Pending"  -> R.drawable.bg_status_pending
            else       -> R.drawable.bg_status_revision
        }
        holder.tvStatus.setBackgroundResource(bg)

        // F2: Row click triggers callback which passes Proposal as Parcelable Bundle
        holder.itemView.setOnClickListener { onItemClick(p) }
    }

    override fun getItemCount() = proposals.size
}