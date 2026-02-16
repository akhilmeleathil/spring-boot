package com.learning.runnerz.run;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class InMemoryRunRepository {

    List<Run> runs = new ArrayList<>();

    public List<Run> findAll() {
        return runs;
    }

    public Optional<Run> findById(Integer id){
         return runs.stream()
                .filter(r -> Objects.equals(r.id(), id))
                .findFirst();
                //.orElseThrow(RuntimeException::new);
    }

    public void create(Run run) {
        runs.add(run);
    }

    public void save(Run run, Integer id) {
        Optional<Run> runByID = findById(id);
        runByID.ifPresent(value -> runs.set(runs.indexOf(value), run));
    }

    public void delete(Integer id){
        runs.removeIf(r->r.id().equals(id));
    }

//    @PostConstruct
//    void init(){
//        runs.add(new Run(
//                1,
//                "Morning Run",
//                LocalDateTime.now(),
//                LocalDateTime.now().plusHours(1),
//                2,
//                Location.OUTDOOR
//        ));
//        runs.add(new Run(
//                2,
//                "Evening Run",
//                LocalDateTime.now(),
//                LocalDateTime.now().plusMinutes(30),
//                3,
//                Location.INDOOR
//        ));
//
//    }
}
