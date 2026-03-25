package au.edu.cqu.cinetrack

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MovieListFragment : Fragment() {

    companion object {
        fun newInstance() = MovieListFragment()
    }

    val myMovieArray: ArrayList<Movie> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        myMovieArray.add(Movie("PlaceHolder", "Endgame", "⭐7.2/10", "Timmy"))
        myMovieArray.add(Movie("PlaceHolder", "Movie 2", "⭐2/10", "Tommy"))
        myMovieArray.add(Movie("PlaceHolder", "Movie 3", "⭐5.1/10", "Tanny"))
        myMovieArray.add(Movie("PlaceHolder", "Movie 4", "⭐9.2/10", "Tinny"))
        myMovieArray.add(Movie("PlaceHolder", "Movie 5", "⭐6.4/10", "Twooy"))
        myMovieArray.add(Movie("PlaceHolder", "Movie 6", "⭐8/10", "Ticky"))

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View {

        val recyclerView = inflater.inflate(R.layout.fragment_list, container, false) as RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(context)

        recyclerView.adapter = MovieAdapter(myMovieArray)
        return recyclerView
    }


}
