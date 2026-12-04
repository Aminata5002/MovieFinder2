package ml.univ.moviefinder2;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder2.adapter.MovieAdapter;
import ml.univ.moviefinder2.databinding.ActivityMainBinding;
import ml.univ.moviefinder2.model.FakeData;
import ml.univ.moviefinder2.model.Movie;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialisation de l'adapter et du RecyclerView
        adapter = new MovieAdapter(movie ->
                Toast.makeText(this, movie.getTitle(), Toast.LENGTH_SHORT).show());
        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count)));
        binding.rvMovies.setAdapter(adapter);
        adapter.setMovies(FakeData.movies());

        // Clic sur le bouton Rechercher
        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();
        List<Movie> result = new ArrayList<>();
        for (Movie m : FakeData.movies()) {
            if (m.getTitle().toLowerCase().contains(query.toLowerCase())) {
                result.add(m);
            }
        }
        adapter.setMovies(result);
        binding.tvMessage.setText(result.isEmpty()
                ? getString(R.string.msg_no_result)
                : getString(R.string.msg_welcome));
    }
}