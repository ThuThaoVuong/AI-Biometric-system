package com.Biometric.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Label")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Label {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Tham chiếu ID thay vì Object Admin
    private Long adminId; 
    
    private String eyeSide;
    private boolean isQuality;
    private int x, y, width, height;

    @ManyToOne
    @JoinColumn(name = "originalImageId")
    private OriginalImage originalImage;

}
