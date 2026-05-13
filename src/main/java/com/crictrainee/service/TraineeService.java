package com.crictrainee.service;

import com.crictrainee.model.Trainee;
import com.crictrainee.repository.TraineeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TraineeService {

    @Autowired
    private TraineeRepository traineeRepository;

    public List<Trainee> getAllTrainees() {
        return traineeRepository.findAll();
    }

    public Trainee getTraineeById(Long id) {
        return traineeRepository.findById(id).orElse(null);
    }

    public Trainee addTrainee(Trainee trainee) {
        double remaining =trainee.getTotalFee() - trainee.getFeePaid();
        trainee.setRemainingFee(remaining);
        return traineeRepository.save(trainee);
    }

    public Trainee updateTrainee(Long id, Trainee updatedTrainee) {
        updatedTrainee.setId(id);
        double remaining = updatedTrainee.getTotalFee() - updatedTrainee.getFeePaid();
        updatedTrainee.setRemainingFee(remaining);
        return traineeRepository.save(updatedTrainee);
    }

    public void deleteTrainee(Long id) {
        traineeRepository.deleteById(id);
    }
}