package com.suyog.movierental.controller;

import com.suyog.movierental.model.Movie;

import com.suyog.movierental.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@CrossOrigin("http://localhost:8080")
public class MovieController {
    @Autowired
    private MovieService movieService;


    @PostMapping
    public Movie createMovie(@RequestBody  Movie movie){
        return movieService.saveMovie(movie);
    }

    @GetMapping
    public List<Movie> getMovies(){
        return movieService.getAllMovies();
    }

    @PutMapping("/{movieId}")
    public Movie updateMovie(@PathVariable  long movieId, @RequestBody  Movie updatedMovie){
        return movieService.updateMovie(movieId,updatedMovie);
    }

    @PostMapping("/{movieId}/actors")
    public Movie addActorToMovie(@PathVariable long movieId, @RequestBody List<Long> actorIds){
        return movieService.addActorsToMovies(movieId,actorIds);
    }

    @GetMapping("/actor/{actorId}")
    public List<Movie> getMoviesByActor(@PathVariable long actorId){
        return movieService.getMoviesByActorId(actorId);
    }

    @GetMapping("/genre/{genre}")
    public List<Movie> getMoviesByGenre(@PathVariable String genre){
        return movieService.getMoviesByGenre(genre);
    }

    @GetMapping("/title")
    public List<Movie> searchMoviesByTitle(@RequestParam String title) {
        return movieService.searchMoviesByTitle(title);
    }

    @GetMapping("/recentMovies")
    public List<Movie> sortMoviesByReleaseDate() {
        return movieService.sortMoviesByReleaseDate();
    }

    @DeleteMapping("/{movieId}")
    public void deleteMovie(@PathVariable long movieId){
        movieService.deleteMovie(movieId);
    }

    @PostMapping("/movies/{actorName}")
    public List<Movie> getMoviesByActorName(@PathVariable  String actorName) {
        return movieService.getMovieByActorName(actorName);
    }




}
