package com.AI.dto;

public class LabelDto {
    private Long id;
    private Long originalImageId;
    private Integer x;
    private Integer y;
    private Integer width;
    private Integer height;
    private String eyeSide; // LEFT_EYE, RIGHT_EYE, UNKNOWN
    public Long getId() {
        return id;
    }
    public Long getOriginalImageId() {
        return originalImageId;
    }
    public Integer getX() {
        return x;
    }
    public Integer getY() {
        return y;
    }
    public Integer getWidth() {
        return width;
    }
    public Integer getHeight() {
        return height;
    }
    public String getEyeSide() {
        return eyeSide;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setOriginalImageId(Long originalImageId) {
        this.originalImageId = originalImageId;
    }
    public void setX(Integer x) {
        this.x = x;
    }
    public void setY(Integer y) {
        this.y = y;
    }
    public void setWidth(Integer width) {
        this.width = width;
    }
    public void setHeight(Integer height) {
        this.height = height;
    }
    public void setEyeSide(String eyeSide) {
        this.eyeSide = eyeSide;
    }
    
    
    
}