package com.suyog.movierental.controller;

import com.suyog.movierental.model.Actor;
import com.suyog.movierental.service.ActorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actors")
@CrossOrigin("http://localhost:8080")
public class ActorController {
    @Autowired
    private ActorService actorService;

    @PostMapping("/actor")
    public Actor addActor(@RequestBody Actor actor) {
        return  actorService.saveActor(actor);
    }

    @PutMapping("/{id}")
    public Actor updateActor(@PathVariable Long id,@RequestBody Actor actor) {
        return  actorService.updateActor(id,actor);
    }

    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable Long id) {
        return  actorService.getActorById(id);
    }

    @GetMapping("/name")
    public List<Actor> searchByName(@RequestParam String name) {
        return  actorService.searchByName(name);
    }

    @GetMapping
    public List<Actor> getAllActors() {
        return actorService.getAllActors();
    }

    @GetMapping("/movie/{movieId}")
    public List<Actor> getActorByMovieId(@PathVariable long movieId) {
        return actorService.getActorByMovieId(movieId);

    }

    @DeleteMapping("/{id}")
    public void deleteActor(@PathVariable long id) {
         actorService.deleteActor(id);
    }

    @GetMapping("/most-featured")
    public List<Actor> getMostFeaturedActors() {
        return actorService.getMostFeaturedActors();
    }

}
