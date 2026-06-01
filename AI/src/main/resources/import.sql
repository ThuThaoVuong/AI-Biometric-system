-- Chèn dữ liệu mẫu cho các mô hình Detection (Phát hiện đối tượng)
INSERT INTO BaseModel (modelName, configPath, type, description) 
VALUES ('yolo11', 'base_model/yolo11n.pt', 'DETECTION', 'YOLOv11 Nano - Fast');


INSERT INTO BaseModel (modelName, configPath, type, description) 
VALUES ('yolo8', 'base_model/yolo8n.pt', 'DETECTION', 'YOLOv8 Nano - Fast');
