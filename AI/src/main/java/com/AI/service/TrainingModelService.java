package com.AI.service;

import com.AI.dto.LabelDto;
import com.AI.dto.OriginalImageDto;
import com.AI.entity.TrainingDetail;
import com.AI.entity.TrainingModel;
import com.AI.repository.TrainingModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AI.client.BiometricClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TrainingModelService {

    private final TrainingModelRepository repository;
    private final TrainingDetailService detailService;
    private final DataPreparationService dataPreparationService;
    private final AIExecutorService aiExecutorService;
    private final BiometricClient biometricClient;

    @Transactional
    public TrainingModel startTraining(TrainingModel req) throws IOException {

        TrainingModel model = repository.findById(req.getId())
                .orElseThrow(() -> new RuntimeException("Training not found"));

        // update config
        model.setBaseModel(req.getBaseModel());
        model.setEpochs(req.getEpochs());
        model.setBatchSize(req.getBatchSize());
        model.setLearningRate(req.getLearningRate());
        model.setSplit(req.getSplit());
        model.setStatus(req.getStatus());

        System.out.println("REQ EPOCHS = " + req.getEpochs());
        System.out.println("REQ BASEMODEL = " + req.getBaseModel());

        repository.save(model);

        // get imageIds from TrainingDetail
        List<Long> imageIds = model.getDetails()
                .stream()
                .map(TrainingDetail::getImageId)
                .toList();

        String ids = imageIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        // FEIGN CALL
        List<OriginalImageDto> images = biometricClient.getImages(ids);

        List<LabelDto> labels = biometricClient.getLabels(ids);

        System.out.println(images.size() + " ảnh " + labels.size() + " nhãn");
        if (images.isEmpty()) {
            throw new RuntimeException("No images found");
        }

        // dataset
        dataPreparationService.prepareDataset(model, images, labels);

        // train
        aiExecutorService.runRealTraining(model);

        return model;
    }

    public TrainingModel getTrainingProgress(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy phiên huấn luyện"));
    }

    @Transactional
    public void saveResult(Long id) {
        TrainingModel model = getTrainingProgress(id);

        if (model.getSaveModelPath() == null || model.getSaveModelPath().isEmpty()) {
            throw new RuntimeException("Không tìm thấy đường dẫn file model!");
        }

        String destinationDir = "D:/training_result/";
        String fileName = "model_detection_" + id + ".pt";
        Path targetPath = Paths.get(destinationDir).resolve(fileName);

        try {
            Path sourcePath = Paths.get(model.getSaveModelPath());

            Files.createDirectories(targetPath.getParent());

            if (Files.exists(sourcePath)) {
                Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);

                model.setStatus("SAVE");
                model.setSaveModelPath(targetPath.toString());
                repository.save(model);

                System.out.println("Đã lưu model thành công: " + targetPath.toString());
            } else {
                throw new IOException("Không tìm thấy file gốc tại: " + sourcePath.toString());
            }

        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi lưu file model sang ổ D:", e);
        }

    }

    @Transactional
    public void cancelTraining(Long id) {
        
        repository.deleteById(id);
    }

    public TrainingModel initTraining(List<Long> imageIds, Long adminId) {

        TrainingModel model = new TrainingModel();
        model.setAdminId(adminId);
        model.setStatus("PENDING");

        model = repository.save(model);

        // lưu training details
        for (Long imageId : imageIds) {
            TrainingDetail detail = new TrainingDetail();
            detail.setImageId(imageId);
            detail.setTrainingModel(model);
            detailService.save(detail);
        }

        return model;
    }
}