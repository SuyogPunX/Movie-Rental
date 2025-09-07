package com.suyog.movierental.serviceimp;

import com.suyog.movierental.model.Actor;

import com.suyog.movierental.repository.ActorRepo;
import com.suyog.movierental.service.ActorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ActorServiceImp implements ActorService {
    @Autowired
    private ActorRepo repo;

    @Override
    public Actor saveActor(Actor actor) {
        boolean exists=repo.existsByNameAndNationality(actor.getName(), actor.getNationality());
        if(exists) {
            throw new RuntimeException("Actor already exists");
        }

        if(actor.getName()==null || actor.getName().trim().isEmpty()) {
            throw new RuntimeException("Actor name is required");
        }
        if(actor.getNationality()==null || actor.getNationality().trim().isEmpty()) {
            throw new RuntimeException("Nationality is required");
        }

        actor.setName(capitalizeFirstLetter(actor.getName()));
        return repo.save(actor);
    }

    @Override
    public Actor updateActor(Long id, Actor updatedActor) {

        if(id == null || id < 0) {
            System.out.println("Invalid ID detected");
            throw new RuntimeException("Actor id is invalid");
        }
        Actor existing = getActorById(id);
        if(updatedActor.getName() != null && !updatedActor.getName().trim().isEmpty()) {
            existing.setName(capitalizeFirstLetter(updatedActor.getName()));
        }

        if(updatedActor.getNationality() != null && !updatedActor.getNationality().trim().isEmpty()) {
            existing.setNationality(capitalizeFirstLetter(updatedActor.getNationality()));
        }

        if(updatedActor.getMovies() != null) {

            Set<Long> movieIds = new HashSet<>();
            updatedActor.getMovies().forEach(movie -> {
                if(!movieIds.add(movie.getId())){
                    throw new RuntimeException("Duplicate movie id " + movie.getId());
                }
            });
            existing.setMovies(updatedActor.getMovies());
        }
        return  repo.save(existing);
    }

    @Override
    public List<Actor> searchByName(String name) {
        if(name==null || name.trim().isEmpty()) {
            throw new RuntimeException("Search cannot be Empty");
        }
        List<Actor> results=repo.searchActorsByName(name.trim());
        if(results.isEmpty()) {
            throw new RuntimeException("No actors found matching name " + name);
        }

        return results;
    }

    @Override
    public List<Actor> getAllActors() {
        List<Actor> actors=repo.findAll();
        if(actors.isEmpty()) {
            throw new RuntimeException("No actors found");
        }
        return actors;
    }

    @Override
    public  void  deleteActor(Long id) {
        if(id<0 || id==null) {
            throw new IllegalArgumentException ("Actor id is invalid");
        }
        if(!repo.existsById(id)) {
            throw new RuntimeException("Actor with id"+ id +"not found");
        }
        repo.deleteById(id);

    }

    @Override
    public List<Actor> getMostFeaturedActors() {
        List<Actor> actors=repo.getMostFeaturedActors();
        if(actors.isEmpty()) {
            throw new RuntimeException("No featured  actors found");
        }
        return actors;
    }

    @Override
    public Actor getActorById(long id) {
        if(id<0){
            throw new RuntimeException("Actor id is invalid");
        }
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Actor with id"+ id +"not found"));

    }

    @Override
    public List<Actor> getActorByMovieId(long movieId) {
        if(movieId<0) {
            throw new RuntimeException("Movie id is invalid");
        }
        List<Actor> actors=repo.getActorsByMovieId(movieId);
        if(actors.isEmpty()) {
            throw new RuntimeException("No actors found");
        }
        return actors;
    }


    private String capitalizeFirstLetter(String string) {
        return Character.toUpperCase(string.charAt(0)) + string.substring(1).toLowerCase();
    }
}
