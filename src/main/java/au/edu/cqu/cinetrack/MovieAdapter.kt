package au.edu.cqu.cinetrack

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class MovieAdapter(var movies: List<Movie>) : RecyclerView.Adapter<MovieAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) : ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item, parent, false);

        return ViewHolder(view)
    }

    override fun getItemCount() = movies.size

    override fun onBindViewHolder(movieHolder: ViewHolder, position: Int) {

        val movie = movies[position]
        movieHolder.bind(movie)
    }

    inner class ViewHolder(val view: View) : RecyclerView.ViewHolder(view), View.OnClickListener {

        lateinit var movie: Movie

        init {
            itemView.setOnClickListener(this)
        }

        fun bind(movie: Movie) {
            this.movie = movie

            val imageView: ImageView = view.findViewById(R.id.image)
            val titleView: TextView = view.findViewById(R.id.title)
            val ratingView: TextView = view.findViewById(R.id.rating)
            val directorNameView: TextView = view.findViewById(R.id.directorName)

            imageView.setImageResource(movie.image)
            titleView.text = movie.title
            ratingView.text = movie.rating
            directorNameView.text = movie.directorName


        }

        override fun onClick(v: View?) {
            Log.d("MovieAdapter", movie.title + " selected")
        }
    }

}
