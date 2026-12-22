# Rotten Potatoes – Movie Catalog

**310-2205 Software Engineering | Semester 2/2569**

Rotten Potatoes is a movie catalog designed for parents and moviegoers who want to find suitable movies without checking every title individually.

The system allows users to filter movies by rating and sort the results by movie name or release date.

[![CI](https://github.com/Thanwarat6810301017/Assignment_1-6810301017-6810301025/actions/workflows/ci.yml/badge.svg)](https://github.com/Thanwarat6810301017/Assignment_1-6810301017-6810301025/actions/workflows/ci.yml)

## Product Vision

For parents and moviegoers who want to find a suitable movie without checking every title, Rotten Potatoes provides a movie catalog that lets users filter movies by rating and sort them by name or release date.

Unlike an unfiltered movie list, our product shows only movies that match the rating selected by the user.

## Target Users

- Parents choosing suitable movies for their family.
- Moviegoers looking for new releases.

## Main Features

- **Filter by rating:** Display movies matching the selected rating.
- **Sort by name:** Organize movies by their names.
- **Sort by release date:** Organize movies by release date.
- **Empty result handling:** Display "No movies with this rating" when no movies match the selected rating.

## Getting Started

### Requirements

- JDK 25
- IntelliJ IDEA
- Git

### Build and Test

Run the following commands in the project terminal.

**Windows:**
```powershell
mvnw.cmd -B verify
```

**macOS / Linux:**
```bash
./mvnw -B verify
```

A successful build should finish with `BUILD SUCCESS`.

## Project Links

- **GitHub Repository:** [Rotten Potatoes](https://github.com/Thanwarat6810301017/Assignment_1-6810301017-6810301025)
- **GitHub Project Board:** [View Project Board](https://github.com/users/6810301025-ux/projects/2)

## Project Documentation

| File | Description |
|---|---|
| `docs/vision.md` | Product vision and customer confirmation |
| `docs/stories.md` | Prioritized user stories |
| `docs/intent/movie-filter.md` | Movie filter intent |
| `docs/lofi/` | Low-fidelity storyboards |
| `docs/board/board.png` | Project board evidence |
| `docs/AI_LOG.md` | AI usage record |

## Risks and Mitigation

| Risk | Likelihood | Impact | Mitigation | Owner |
|---|---|---|---|---|
| Requirements do not match customer expectations | Medium | High | Ask the customer proxy to confirm the vision and user stories, and review changes | Thanwarat6810301017 |
| AI-generated code or tests do not meet requirements | Medium | High | Review every line, write tests from requirements, and record AI usage in `docs/AI_LOG.md` | 6810301025-ux |
| Existing features break after code changes | Medium | Medium | Run `./mvnw -B verify` before pushing and wait for green CI before merging | 6810301025-ux |
| Work is not completed before the deadline | Medium | High | Prioritize stories and review the project board regularly | Thanwarat6810301017 |

## Customer Confirmation

- **Confirmed by:** Thanwarat6810301017
- **Date:** 22 December 2026
- **Feedback:** Vision and all 6 user stories match the requirements, and the priority order is appropriate.
- **Empty result requirement:** Must display "No movies with this rating" alongside the empty list.

## AI Policy

This project follows the AI usage policy specified in the course requirements. AI assistance must be recorded in `docs/AI_LOG.md`.

## Project Summary

This project delivers the Rotten Potatoes movie catalog that allows parents and moviegoers to filter movies by rating, sort results by name or release date, and handle empty results clearly with the message "No movies with this rating". The project includes product vision, 6 prioritized user stories, low-fidelity storyboards, automated acceptance tests with CI, a project board, and a risk mitigation plan.

## References

- [GitHub Actions](https://github.com/features/actions)
- [Apache Maven](https://maven.apache.org/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [JUnit](https://junit.org/)
