# Intent: Filter movies by rating

## Who
A concerned parent choosing a movie for the family.

## Problem
The parent cannot quickly tell which movies in the catalog are appropriate without checking them one by one.

## Goal
The parent picks one rating (G, PG, PG-13, R or NC-17) and sees only the movies with that rating.

## Success
- Every movie shown has the chosen rating.
- No movie with that rating is missing.

## Out of scope
- Login and personal data
- Database storage

## Open questions for the customer proxy
- When no movie matches, should the parent see the message "No movies with this rating"?