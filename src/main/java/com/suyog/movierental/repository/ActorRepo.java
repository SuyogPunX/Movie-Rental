package com.suyog.movierental.repository;

import com.suyog.movierental.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActorRepo extends JpaRepository<Actor, Long> {

    boolean existsByNameAndNationality(String name, String nationality);

    @Query("SELECT a FROM Actor a WHERE(a.name) LIKE LOWER(CONCAT('%',:name,'%'))")
    List<Actor> searchActorsByName(String name);

    @Query("SELECT a FROM Actor a JOIN a.movies m GROUP BY a.id ORDER BY COUNT(m.id) DESC")
    List<Actor> getMostFeaturedActors();


    @Query("SELECT a FROM Actor a JOIN a.movies m WHERE m.id= :movieId")
    List<Actor> getActorsByMovieId(long movieId);

}
