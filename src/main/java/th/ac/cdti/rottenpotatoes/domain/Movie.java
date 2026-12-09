package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A movie in the Rotten Potatoes catalog.
 *
 * @param title non-blank title (leading and trailing whitespace is stripped)
 * @param rating MPAA rating, or null if released before {@link ReleasePolicy#MPAA_START}
 * @param description optional synopsis (null is normalized to empty string)
 * @param releaseDate release date, year 1930 or later
 */
public record Movie(String title, Rating rating, String description, LocalDate releaseDate)
        implements Comparable<Movie> {

    /** Creates a validated movie record. */
    public Movie {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(releaseDate, "releaseDate");
        if (title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (releaseDate.getYear() < 1930) {
            throw new IllegalArgumentException("release year must be 1930 or later");
        }
        if (!ReleasePolicy.isAllowed(releaseDate, rating)) {
            throw new IllegalArgumentException(
                    "rating is required on or after " + ReleasePolicy.MPAA_START);
        }
        title = title.strip();
        description = description == null ? "" : description;
    }

    @Override
    public int compareTo(Movie other) {
        return title.compareToIgnoreCase(other.title);
    }
}