Feature: Unrated movies
  As a moviegoer
  So that I can also browse classic movies
  I want movies released before the rating system to be listed without a rating

  Scenario: Happy path - an old movie without a rating is listed
    Given an unrated movie "Casablanca" released in 1942 is in the catalog
    And a movie "Alien" rated "R" released in 1979 is in the catalog
    When I sort movies alphabetically
    Then I should see the titles "Alien, Casablanca" in that order

  Scenario: Sad path - a newer movie without a rating is rejected
    When I try to add an unrated movie "Love Story" released in 1970
    Then the movie should be rejected because a rating is required