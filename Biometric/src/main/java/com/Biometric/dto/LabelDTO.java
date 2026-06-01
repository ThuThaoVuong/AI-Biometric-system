package com.Biometric.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LabelDTO {
    private Long id;
    private Long originalImageId;
    private Integer x;
    private Integer y;
    private Integer width;
    private Integer height;
    private String eyeSide;
}
