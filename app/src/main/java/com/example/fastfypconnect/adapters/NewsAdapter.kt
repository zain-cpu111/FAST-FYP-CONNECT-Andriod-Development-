package com.example.fastfypconnect.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.NewsArticle

// F1: RecyclerView adapter for API news articles
class NewsAdapter(
    private var articles: List<NewsArticle>
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNewsTitle:    TextView = itemView.findViewById(R.id.tvNewsTitle)
        val tvNewsAuthor:   TextView = itemView.findViewById(R.id.tvNewsAuthor)
        val tvNewsPoints:   TextView = itemView.findViewById(R.id.tvNewsPoints)
        val tvNewsComments: TextView = itemView.findViewById(R.id.tvNewsComments)
        val tvNewsDate:     TextView = itemView.findViewById(R.id.tvNewsDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news_row, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val article = articles[position]
        holder.tvNewsTitle.text    = article.title
        holder.tvNewsAuthor.text   = "By ${article.author}"
        holder.tvNewsPoints.text   = "▲ ${article.points} pts"
        holder.tvNewsComments.text = "💬 ${article.numComments}"
        holder.tvNewsDate.text     = article.createdAt.take(10)
    }

    override fun getItemCount() = articles.size

    fun updateArticles(newList: List<NewsArticle>) {
        articles = newList
        notifyDataSetChanged()
    }
}