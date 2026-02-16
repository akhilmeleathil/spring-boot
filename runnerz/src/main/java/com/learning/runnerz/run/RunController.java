package com.learning.runnerz.run;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/run")
public class RunController {

//    private final InMemoryRunRepository runRepository;
    private final RunRepository runRepository;
//    private final JdbcRunRepository runRepository;

    RunController(RunRepository runRepository){
        this.runRepository = runRepository;
    }

    @GetMapping
    public List<Run> findAll(){
       return runRepository.findAll();
    }

    @GetMapping("/{id}")
    Run findById(@PathVariable Integer id){
        Optional<Run> runById = runRepository.findById(id);
        if(runById.isEmpty()){
            throw new RunNotFoundException();

        }
        return runById.get();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    void createRun(@Valid @RequestBody Run run){
        runRepository.save(run);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    void updateRun(@Valid @RequestBody Run run,@PathVariable Integer id){
        runRepository.save(run);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void deleteRun(@PathVariable Integer id){
        runRepository.deleteById(id);
    }
}
