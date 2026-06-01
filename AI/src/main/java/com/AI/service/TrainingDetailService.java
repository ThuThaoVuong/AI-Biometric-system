package com.AI.service;

import java.util.List;
import java.util.stream.Collectors;

import com.AI.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.AI.repository.TrainingDetailRepository;

@Service
public class TrainingDetailService {
    @Autowired
    private TrainingDetailRepository repository;


    public List<Long> getImageIdsByTrainingId(Long trainingId) {
        return repository.findByTrainingModelId(trainingId)
                .stream().map(TrainingDetail::getImageId).collect(Collectors.toList());
    }

    public void save(TrainingDetail t){
        repository.save(t);
    }
}