package com.crictrainee.controller;

import com.crictrainee.model.Trainee;
import com.crictrainee.service.TraineeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trainees")
public class TraineeController {

    @Autowired
    private TraineeService traineeService;

    @GetMapping
    public List<Trainee> getAllTrainees() {
        return traineeService.getAllTrainees();
    }

    @GetMapping("/{id}")
    public Trainee getTraineeById(@PathVariable Long id) {
        return traineeService.getTraineeById(id);
    }

    @PostMapping
    public Trainee addTrainee(@RequestBody Trainee trainee) {
        return traineeService.addTrainee(trainee);
    }

    @PutMapping("/{id}")
    public Trainee updateTrainee(@PathVariable Long id, @RequestBody Trainee trainee) {
        return traineeService.updateTrainee(id, trainee);
    }

    @DeleteMapping("/{id}")
    public void deleteTrainee(@PathVariable Long id) {
        traineeService.deleteTrainee(id);
    }
}