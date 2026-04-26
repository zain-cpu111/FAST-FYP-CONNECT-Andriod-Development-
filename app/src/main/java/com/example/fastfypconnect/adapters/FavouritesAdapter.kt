package com.example.fastfypconnect.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.FavouriteIdea

// F3: RecyclerView adapter for SQLite favourites with Delete button
class FavouritesAdapter(
    private var favourites: List<FavouriteIdea>,
    private val onDeleteClick: (FavouriteIdea) -> Unit,
    private val onEditClick:   (FavouriteIdea) -> Unit
) : RecyclerView.Adapter<FavouritesAdapter.FavViewHolder>() {

    class FavViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFavTitle:      TextView    = itemView.findViewById(R.id.tvFavTitle)
        val tvFavDomain:     TextView    = itemView.findViewById(R.id.tvFavDomain)
        val tvFavSupervisor: TextView    = itemView.findViewById(R.id.tvFavSupervisor)
        val tvFavSlots:      TextView    = itemView.findViewById(R.id.tvFavSlots)
        val tvFavStatus:     TextView    = itemView.findViewById(R.id.tvFavStatus)
        val tvFavSavedAt:    TextView    = itemView.findViewById(R.id.tvFavSavedAt)
        val btnDelete:       ImageButton = itemView.findViewById(R.id.btnDeleteFav)
        val btnEdit:         ImageButton = itemView.findViewById(R.id.btnEditFav)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favourite_row, parent, false)
        return FavViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        val fav = favourites[position]
        holder.tvFavTitle.text      = fav.title
        holder.tvFavDomain.text     = fav.domain
        holder.tvFavSupervisor.text = "👤 ${fav.supervisor}"
        holder.tvFavSlots.text      = "👥 ${fav.slots}"
        holder.tvFavSavedAt.text    = "Saved: ${fav.savedAt}"

        val statusBg = if (fav.status == "Closed") R.drawable.bg_status_pending
        else R.drawable.bg_status_approved
        holder.tvFavStatus.setBackgroundResource(statusBg)
        holder.tvFavStatus.text = fav.status

        holder.btnDelete.setOnClickListener { onDeleteClick(fav) }
        holder.btnEdit.setOnClickListener   { onEditClick(fav)   }
    }

    override fun getItemCount() = favourites.size

    fun updateList(newList: List<FavouriteIdea>) {
        favourites = newList
        notifyDataSetChanged()
    }
}