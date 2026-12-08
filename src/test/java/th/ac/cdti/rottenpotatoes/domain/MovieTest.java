package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class MovieTest {

    @Test
    void stripsSpacesAroundTheTitle() {
        Movie movie = new Movie("  Aladdin ", Rating.G, "", LocalDate.of(1992, 11, 25));
        assertThat(movie.title()).isEqualTo("Aladdin");
    }

    @Test
    void rejectsBlankTitle() {
        assertThatThrownBy(() -> new Movie(" ", Rating.G, "", LocalDate.of(1992, 11, 25)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("title");
    }

    @Test
    void rejectsReleaseBefore1930() {
        assertThatThrownBy(() -> new Movie("Metropolis", Rating.G, "", LocalDate.of(1927, 1, 10)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1930");
    }

    @Test
    void ordersByTitleIgnoringCase() {
        Movie a = new Movie("aladdin", Rating.G, "", LocalDate.of(1992, 11, 25));
        Movie b = new Movie("Beauty and the Beast", Rating.G, "", LocalDate.of(1991, 11, 22));
        assertThat(a).isLessThan(b);
    }

    @Test
    void allowsUnratedMovieBefore1Nov1968() {
        Movie movie = new Movie("Psycho", null, "", LocalDate.of(1960, 9, 8));
        assertThat(movie.rating()).isNull();
    }

    @Test
    void rejectsUnratedMovieOnOrAfter1Nov1968() {
        assertThatThrownBy(() -> new Movie("2001", null, "", LocalDate.of(1968, 11, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void allowsRatedMovieOn1Nov1968() {
        Movie movie = new Movie("2001", Rating.G, "", LocalDate.of(1968, 11, 1));
        assertThat(movie.rating()).isEqualTo(Rating.G);
    }
}