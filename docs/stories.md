# User Stories

| Priority | Story | Points |
|---|---|---|
| 1 | Filter movies by rating | 3 |
| 2 | Find a movie by title | 2 |
| 3 | Sort movies | 2 |
| 4 | Read movie details | 1 |
| 5 | Require a rating for newer movies | 3 |
| 6 | Reject duplicate titles | 2 |

## 1. Filter movies by rating
As a concerned parent, I want to see only movies with a chosen rating, so that I can quickly browse movies appropriate for my family.
- Happy: choosing PG-13 shows only PG-13 movies.
- Sad: choosing a rating with no movies shows no movies.

## 2. Find a movie by title
As a moviegoer, I want to find a movie by its title, so that I can check whether it is in the catalog.
- Happy: searching "alien" finds "Alien" (letter case is ignored).
- Sad: searching a title that is not in the catalog finds nothing.

## 3. Sort movies
As a moviegoer, I want the movie list sorted newest first or alphabetically, so that I can find new releases and browse by name.
- Happy: newest first shows the latest release at the top.
- Sad: sorting an empty catalog shows no movies.

## 4. Read movie details
As a concerned parent, I want to read a movie's rating, release date and description, so that I can decide whether my family should watch it.
- Happy: opening "Alien" shows its rating, release date and description.
- Sad: a movie without a description shows an empty description.

## 5. Require a rating for newer movies
As a catalog manager, I want movies released on or after 1968-11-01 to require a rating, so that parents are not shown newer movies without one.
- Happy: an unrated movie released before 1968-11-01 is accepted.
- Sad: an unrated movie released on or after 1968-11-01 is rejected.

## 6. Reject duplicate titles
As a catalog manager, I want duplicate titles to be rejected, so that each title refers to only one movie.
- Happy: movies with different titles are accepted.
- Sad: adding "Alien" and "ALIEN" together is rejected.