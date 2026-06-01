package com.AI.entity;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TrainingModel")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class TrainingModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "baseModelId", nullable = true)
    private BaseModel baseModel;

    private Long adminId; 
    private int epochs;
    private double learningRate;
    private int batchSize;
    private double split;
    private String status;
    private float accuracy;
    private String saveModelPath;
    private Date createdAt;

    @OneToMany(mappedBy = "trainingModel", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainingDetail> details;
}