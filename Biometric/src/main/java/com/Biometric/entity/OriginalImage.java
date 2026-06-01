package com.Biometric.entity;

import java.sql.Date;

import java.util.List;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "OriginalImage")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class OriginalImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String imagePath;

    @JsonProperty("isProcessed")
    private boolean isProcessed;
    private Date uploadDate;

    // Tham chiếu ID thay vì Object Staff
    private Long staffId; 

    @OneToMany(mappedBy = "originalImage", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Label> labels;
}