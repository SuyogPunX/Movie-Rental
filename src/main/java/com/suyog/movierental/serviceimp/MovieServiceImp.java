package com.suyog.movierental.serviceimp;


import com.suyog.movierental.model.Actor;
import com.suyog.movierental.model.Movie;
import com.suyog.movierental.repository.MovieRepo;
import com.suyog.movierental.service.ActorService;
import com.suyog.movierental.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MovieServiceImp implements MovieService {
    @Autowired
    MovieRepo movieRepo;

    @Autowired
    private ActorService actorService;

    @Override
    public Movie saveMovie(Movie movie) {
        if(!StringUtils.hasText(movie.getTitle())){
            throw new IllegalArgumentException("Movie title cannot be empty");
        }
        if(movie.getReleaseDate()==null){
            throw new IllegalArgumentException("Release date cannot be empty");
        }
        if(movie.getGenre()==null){
            throw new IllegalArgumentException("Genre cannot be empty");
        }
        if(movieRepo.existsByTitleIgnoreCaseAndReleaseDate(movie.getTitle(),movie.getReleaseDate())){
            throw new IllegalArgumentException("Title and Release date already exists");
        }

        String title = movie.getTitle().trim().toUpperCase().charAt(0) + movie.getTitle().substring(1);
        movie.setTitle(title);
        return movieRepo.save(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepo.findAll();
    }

    @Override
    public Movie updateMovie(long movieId, Movie updatedMovie) {
       if(movieId==0 || movieId<0){
           throw new IllegalArgumentException("Invalid movie id");
       }
       Movie existingMovie = movieRepo.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie not found"));

       if(StringUtils.hasText(updatedMovie.getTitle())){
           existingMovie.setTitle(updatedMovie.getTitle().trim());
       }
       if(StringUtils.hasText(updatedMovie.getGenre())){
           existingMovie.setGenre(updatedMovie.getGenre().trim());
       }
       if(updatedMovie.getReleaseDate()!=null){
           existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
       }

       double newPrice=updatedMovie.getRentalPrice();
        if (newPrice <= 0) {
            throw new IllegalArgumentException("Rental price cannot be negative or 0");
        }
        existingMovie.setRentalPrice(newPrice);

        if(updatedMovie.getActors()!=null){
            Set<Long> actorIds=new HashSet<>();
            updatedMovie.getActors().forEach(actor->{
                if(!actorIds.add(actor.getId())){
                    throw new IllegalArgumentException("Actor id already exists"+actor.getId());
                }
            });
            existingMovie.setActors(updatedMovie.getActors());
        }

        return movieRepo.save(existingMovie);
    }

    @Override
    public Movie addActorsToMovies(long movieId, List<Long> actorIds) {
        if(movieId<=0){
            throw new IllegalArgumentException("Invalid movie id");
        }
        Movie movie=movieRepo.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        Set<Long> existingActors=movie.getActors().stream()
                .map(Actor::getId)
                .collect(Collectors.toSet());

        List<Actor> newActors=actorIds.stream()
                .filter(id->{
                    if (existingActors.contains(id)) {
                        System.out.println("Actor with id " + id + " already exists,skipping");
                        return false;
                    }
                    return true;
                })
                .map(actorService::getActorById)
                .collect((Collectors.toList()));
        movie.getActors().addAll(newActors);
        return movieRepo.save(movie);
    }

    @Override
    public List<Movie> getMoviesByActorId(long actorId) {
        if(actorId<=0){
            throw new IllegalArgumentException("Invalid movie id");
        }
        List<Movie> movies=movieRepo.findByActorsId(actorId);
        if(movies.isEmpty()){
            throw new IllegalArgumentException("Movie not found with id " + actorId);
        }
        return movies;
    }

    @Override
    public List<Movie> getMoviesByGenre(String genre) {
        if(!StringUtils.hasText(genre)){
            throw new IllegalArgumentException("Genre cannot be empty");
        }
        List<Movie> movies=movieRepo.findByGenre(genre.trim());
        if(movies.isEmpty()){
            throw new IllegalArgumentException("Movie not found with genre " + genre);
        }
        return movies;
    }

    @Override
    public List<Movie> searchMoviesByTitle(String title) {
        if(!StringUtils.hasText(title)){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        List<Movie> movies=movieRepo.findByTitleContainingIgnoreCase(title.trim());
        if(movies.isEmpty()){
            throw new IllegalArgumentException("Movie not found with title " + title);
        }
        return movies;
    }

    @Override
    public List<Movie> sortMoviesByReleaseDate() {
        List<Movie> movies=movieRepo.findAllByOrderByReleaseDateDesc();
        if(movies.isEmpty()){
            throw new IllegalArgumentException("No movies found to sort");
        }
        return movies;
    }

    @Override
    public void deleteMovie(long movieId) {
        if(movieId<=0){
            throw new IllegalArgumentException("Invalid movie id");
        }
        if(!movieRepo.existsById(movieId)){
            throw new IllegalArgumentException("Movie not found with id " + movieId);
        }
        movieRepo.deleteById(movieId);
    }

    @Override
    public List<Movie> getMovieByActorName(String actorName) {
        if(!StringUtils.hasText(actorName)){
            throw new IllegalArgumentException("Actor name cannot be empty");
        }
        List<Movie> movies=movieRepo.getMovieByActorName(actorName.trim());
        if(movies.isEmpty()){
            throw new IllegalArgumentException("Movie not found with name " + actorName);
        }
        return movies ;
    }

    @Override
    public Movie getMovieById(Long movieId) {
        if(movieId<=0){
            throw new IllegalArgumentException("Invalid movie id");
        }
        return movieRepo.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie not found with id " + movieId));
    }
}


