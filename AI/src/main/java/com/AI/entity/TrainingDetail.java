package com.AI.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TrainingDetail")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainingDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tham chiếu ID của ảnh từ Biometric Service
    private Long imageId; 

    @ManyToOne
    @JoinColumn(name = "trainingModelId")
    private TrainingModel trainingModel;
}