package com.suyog.movierental.repository;

import com.suyog.movierental.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MovieRepo extends JpaRepository<Movie, Long> {

    boolean existsByTitleIgnoreCaseAndReleaseDate(String title, LocalDate releaseDate);
    List<Movie> findByActorsId(long actorId);


    List<Movie> findByGenre(String genre);


    List<Movie> findByTitleContainingIgnoreCase(String trim);

    List<Movie> findAllByOrderByReleaseDateDesc();

    @Query("SELECT m FROM Movie m JOIN m.actors a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :actorName, '%'))")
    List<Movie> getMovieByActorName(String actorName);
}
