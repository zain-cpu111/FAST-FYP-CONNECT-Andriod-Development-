package com.example.fastfypconnect.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.FypIdea

class IdeasAdapter(
    private var ideas: List<FypIdea>,
    private val onItemClick:     (FypIdea) -> Unit,
    private val onFavouriteClick: (FypIdea) -> Unit = {}
) : RecyclerView.Adapter<IdeasAdapter.IdeaViewHolder>() {

    class IdeaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle:      TextView    = itemView.findViewById(R.id.tvIdeaTitle)
        val tvDomain:     TextView    = itemView.findViewById(R.id.tvIdeaDomain)
        val tvSupervisor: TextView    = itemView.findViewById(R.id.tvIdeaSupervisor)
        val tvSlots:      TextView    = itemView.findViewById(R.id.tvIdeaSlots)
        val tvSkills:     TextView    = itemView.findViewById(R.id.tvIdeaSkills)
        val tvStatus:     TextView    = itemView.findViewById(R.id.tvIdeaStatus)
        val btnView:      Button      = itemView.findViewById(R.id.btnViewIdea)
        val btnFavourite: ImageButton = itemView.findViewById(R.id.btnFavouriteIdea)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IdeaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_idea_row, parent, false)
        return IdeaViewHolder(view)
    }

    override fun onBindViewHolder(holder: IdeaViewHolder, position: Int) {
        val idea = ideas[position]
        holder.tvTitle.text      = idea.title
        holder.tvDomain.text     = idea.domain
        holder.tvSupervisor.text = "👤 ${idea.supervisor}"
        holder.tvSlots.text      = "👥 ${idea.filledSlots}/${idea.teamSize} slots"
        holder.tvSkills.text     = idea.skills.take(3).joinToString(" · ")
        holder.tvStatus.text     = idea.status

        val statusBg = if (idea.status == "Closed") R.drawable.bg_status_pending
        else R.drawable.bg_status_approved
        holder.tvStatus.setBackgroundResource(statusBg)

        holder.itemView.setOnClickListener      { onItemClick(idea) }
        holder.btnView.setOnClickListener       { onItemClick(idea) }
        holder.btnFavourite.setOnClickListener  { onFavouriteClick(idea) }
    }

    override fun getItemCount() = ideas.size

    fun updateList(newList: List<FypIdea>) {
        ideas = newList
        notifyDataSetChanged()
    }
}