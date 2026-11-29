package th.ac.cdti.rottenpotatoes.acceptance;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MovieSteps {

    private final List<Movie> movies = new ArrayList<>();
    private List<Movie> shown;

    @Given("a movie {string} rated {string} released in {int} is in the catalog")
    public void aMovieIsInTheCatalog(String title, String rating, int year) {
        movies.add(new Movie(title, Rating.fromLabel(rating), "", LocalDate.of(year, 1, 1)));
    }

    @When("I filter movies by rating {string}")
    public void iFilterMoviesByRating(String rating) {
        MovieCatalog catalog = new MovieCatalog(movies);
        shown = catalog.byRating(Rating.fromLabel(rating));
    }

    @Then("I should see {string}")
    public void iShouldSee(String title) {
        assertTrue(shown.stream().anyMatch(m -> m.title().equals(title)),
                "Expected to see movie: " + title);
    }

    @Then("I should not see {string}")
    public void iShouldNotSee(String title) {
        assertFalse(shown.stream().anyMatch(m -> m.title().equals(title)),
                "Expected not to see movie: " + title);
    }

    @Then("I should see no movies")
    public void iShouldSeeNoMovies() {
        assertTrue(shown.isEmpty(), "Expected no movies, but found: " + shown);
    }
}