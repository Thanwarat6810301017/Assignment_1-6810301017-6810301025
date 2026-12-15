package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.ArrayList;

/** An immutable catalog of movies with unique case-insensitive titles. */
public final class MovieCatalog {

    private final List<Movie> movies;

    /**
     * Creates a movie catalog from the given list of movies.
     *
     * @param movies the movies to include; titles must be unique ignoring case
     * @throws IllegalArgumentException if two movies have the same title ignoring case
     */
    public MovieCatalog(List<Movie> movies) {
        this.movies = List.copyOf(movies);
        checkRep();
    }

    private void checkRep() {
        Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Movie movie : movies) {
            if (!seen.add(movie.title())) {
                throw new IllegalArgumentException("duplicate movie title: " + movie.title());
            }
        }
    }

    public List<Movie> byRating(Rating rating) {
        return movies.stream().filter(movie -> movie.rating() == rating).sorted().toList();
    }

    public List<String> titlesSorted() {
        return movies.stream().sorted().map(Movie::title).toList();
    }

    public List<Movie> newestFirst(int limit) {
        return movies.stream()
                .sorted(Comparator.comparing(Movie::releaseDate).reversed())
                .limit(limit)
                .toList();
    }

    /**
     * Finds all movies that have the given rating.
     *
     * @param rating the rating to search for, or {@code null} to get every movie
     * @return a list of the matching movies, sorted by title for a consistent display
     */
    public List<Movie> findByRating(Rating rating) {
        List<Movie> result = new ArrayList<>();
        if (rating == null) {
            // No filter requested: return everything so the caller never gets a surprise.
            result.addAll(movies);
            return result;
        }
        for (Movie movie : movies) {
            if (movie.rating().label().equals(rating.label())) {
                result.add(movie);
            }
        }
        // Keep the same order as byRating so both methods look the same on the page.
        result.sort(Comparator.comparing(Movie::title, String.CASE_INSENSITIVE_ORDER));
        return result;
    }


    public Optional<Movie> findByTitle(String title) {
        return movies.stream()
                .filter(movie -> movie.title().equalsIgnoreCase(title))
                .findFirst();
    }
}