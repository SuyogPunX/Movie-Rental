package com.suyog.movierental.service;

import com.suyog.movierental.model.Movie;

import java.util.List;

public interface MovieService {
    Movie saveMovie(Movie movie);

    List<Movie> getAllMovies();

    Movie updateMovie(long movieId, Movie updatedMovie);

    Movie addActorsToMovies(long movieId, List<Long> actorIds);

    List<Movie> getMoviesByActorId(long actorId);

    List<Movie> getMoviesByGenre(String genre);

    List<Movie> searchMoviesByTitle(String title);

    List<Movie> sortMoviesByReleaseDate();

    void  deleteMovie(long movieId);

    List<Movie> getMovieByActorName(String actorName);

    Movie getMovieById(Long movieId);
}
