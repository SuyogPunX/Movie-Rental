package com.suyog.movierental.service;

import com.suyog.movierental.model.Actor;

import java.util.List;


public interface ActorService {
    Actor saveActor(Actor actor);

    Actor updateActor(Long id, Actor actor);

    List<Actor> searchByName(String name);

    List<Actor> getAllActors();

    void  deleteActor(Long id);

    Actor getActorById(long id);

    List<Actor> getMostFeaturedActors();

    List<Actor> getActorByMovieId(long movieid);
}
