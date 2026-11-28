package com.movieroulette;

public class App 
{
    public static void main( String[] args ) {

        MovieCollection movieCollection = new MovieCollection();

        movieCollection.addMovie(new Movie("Pulp Fiction", 1995, "crime", true));
        movieCollection.addMovie(new Movie("Mad Max: Fury Road", true));
        movieCollection.addMovie(new Movie("Stalker", false));
        movieCollection.addMovie(new Movie("A Few Good Man", false));
        movieCollection.addMovie(new Movie("Leon: The Professional", false));
        movieCollection.addMovie(new Movie("Godzilla Minus One", true));

        /*
        Movie randomMovie1 = movieCollection.getRandomMovie(); 
        System.out.println(randomMovie1.getTitle());
        movieCollection.markMovieAsWatched(randomMovie1.getTitle());

        Movie randomMovie2 = movieCollection.getRandomMovie();
        System.out.println(randomMovie2.getTitle());
        System.out.println(randomMovie2.isWatched());
        */

        movieCollection.listMovies(false);

    }
}
