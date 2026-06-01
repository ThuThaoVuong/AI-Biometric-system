package com.AI.service;

import com.AI.entity.BaseModel;
import com.AI.repository.BaseModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BaseModelService {
    @Autowired
    private BaseModelRepository repository;

    public List<BaseModel> getAllModels() {
        return repository.findAll();
    }

    public BaseModel getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy base model!"));
    }

    public List<BaseModel> getByType(String type){
        return repository.findByType(type);
    }

    public BaseModel save(BaseModel model) {
        return repository.save(model);
    }
}
