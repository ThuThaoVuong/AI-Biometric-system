package com.AI.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.AI.entity.TrainingModel;
import com.AI.repository.BaseModelRepository;
import com.AI.repository.TrainingModelRepository;

@Service
public class AIExecutorService {

    @Autowired 
    private TrainingModelRepository repository;

    @Autowired 
    private BaseModelRepository base;

    //  ROOT Python project
    private final String PYTHON_ROOT = "D:/bio/";

    @Async("taskExecutor")
    public void runRealTraining(TrainingModel model) {

        String workingDir = "D:/training_bio/" + model.getId() + "/";

        try {
            
            String baseModelRelative = base.findById(model.getBaseModel().getId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy base model"))
                    .getConfigPath();

           
            String baseModelFullPath = PYTHON_ROOT + baseModelRelative;

            System.out.println("BASE MODEL: " + baseModelFullPath);
            System.out.println("DATA YAML: " + workingDir + "data.yaml");

            ProcessBuilder pb = new ProcessBuilder(
                    "python", "train.py",
                    "--id", model.getId().toString(),
                    "--model_path", baseModelFullPath,
                    "--data", workingDir + "data.yaml",
                    "--lr", String.valueOf(model.getLearningRate()),
                    "--epochs", String.valueOf(model.getEpochs()),
                    "--batch", String.valueOf(model.getBatchSize())
            );

            
            pb.directory(new File(PYTHON_ROOT));

            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("[YOLO-LOG]: " + line);

                
                if (line.startsWith("ACCURACY:")) {
                    try {
                        model.setAccuracy(
                                Float.parseFloat(line.split(":")[1].trim())
                        );
                    } catch (Exception ignore) {}
                }
            }

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                model.setStatus("COMPLETED");

                
                String resultPath = PYTHON_ROOT + "runs/detect/runs/train/exp_" 
                        + model.getId() + "/weights/best.pt";

                model.setSaveModelPath(resultPath);

                System.out.println("TRAIN SUCCESS: " + resultPath);

            } else {
                model.setStatus("FAILED");
                System.out.println("TRAIN FAILED - exitCode: " + exitCode);
            }

        } catch (Exception e) {
            model.setStatus("FAILED");
            e.printStackTrace();
        } finally {
            repository.save(model);
        }
    }
}