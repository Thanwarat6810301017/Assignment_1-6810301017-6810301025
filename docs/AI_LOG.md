# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-15 | Thanwarat6810301017 & 6810301025-ux | Instructor sample draft (`1.2_sample_draft_reply.md`) & Gemini | Initial `findByRating` draft code, review checklist guidance, and refactored implementation matching Javadoc contract `b065e83` | Verified line-by-line against Javadoc contract `b065e83`, executed 4 contract-based JUnit tests and full suite via `./mvnw -B test` and `./mvnw -B verify` (47 tests passed, JaCoCo coverage gate passed) | Rejected initial draft defects (modifiable list, null handling, alphabetical sort, `.label()` comparison); kept contract-compliant implementation and tests |
| 2026-12-22 | Thanwarat6810301017 & 6810301025-ux | Gemini (images), Claude (review) | Lo-Fi storyboards `docs/lofi/find-by-title.jpg` and `docs/lofi/movie-details.jpg` | Visually checked screen order and alternate cases against `docs/stories.md` | Kept both images |