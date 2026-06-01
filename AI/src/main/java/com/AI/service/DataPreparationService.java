package com.AI.service;

import com.AI.dto.LabelDto;
import com.AI.dto.OriginalImageDto;
import com.AI.entity.TrainingModel;

import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DataPreparationService {

    private final String ROOT_TRAINING_PATH = "D:/training_bio/";
    private final String DATA_ROOT = "D:/data/";

    public void prepareDataset(TrainingModel train, List<OriginalImageDto> images, List<LabelDto> labels)
            throws IOException {

        String workingDir = ROOT_TRAINING_PATH + train.getId() + "/";

        System.out.println("PREPARE DATASET: " + workingDir);

        String[] folders = { "train/images", "train/labels", "val/images", "val/labels" };
        for (String folder : folders) {
            Files.createDirectories(Paths.get(workingDir + folder));
        }

        labels.forEach(l -> System.out.println("LABEL : id=" + l.getId() +
                " imageId=" + l.getOriginalImageId()));

        //Map<Long, List<LabelDto>> labelMap = labels.stream()
        //        .filter(l -> l.getOriginalImageId() != null)
        //        .collect(Collectors.groupingBy(LabelDto::getOriginalImageId));

        Map<Long, List<LabelDto>> labelMap = new HashMap<>();

        for (LabelDto l : labels) {

            if (l.getOriginalImageId() == null) {
                continue;
            }
            Long imageId = l.getOriginalImageId();
            if (!labelMap.containsKey(imageId)) {
                labelMap.put(imageId, new ArrayList<>());
            }
            labelMap.get(imageId).add(l);
        }

        Collections.shuffle(images);

        int trainCount = (int) (images.size() * train.getSplit());

        if (trainCount <= 0)
            trainCount = 1;
        if (trainCount >= images.size())
            trainCount = images.size() - 1;

        for (int i = 0; i < images.size(); i++) {
            OriginalImageDto img = images.get(i);

            String subDir = (i < trainCount) ? "train/" : "val/";

            List<LabelDto> imgLabels = labelMap.getOrDefault(img.getId(), new ArrayList<>());
            if (imgLabels.isEmpty())
                continue;

            saveToDisk(img, imgLabels, workingDir + subDir);
        }

        writeYamlConfig(workingDir);

        System.out.println("DATASET READY!");
    }

    private boolean saveToDisk(OriginalImageDto imgDto, List<LabelDto> labels, String targetPath) {

        try {
            File sourceFile = buildImageFile(imgDto);

            if (!sourceFile.exists()) {
                System.out.println("Missing file: " + sourceFile.getAbsolutePath());
                return false;
            }

            BufferedImage bimg = ImageIO.read(sourceFile);
            if (bimg == null) {
                System.out.println("Không đọc được ảnh: " + sourceFile.getName());
                return false;
            }

            int W = bimg.getWidth();
            int H = bimg.getHeight();

            if (W == 0 || H == 0) {
                System.out.println("Ảnh lỗi size = 0");
                return false;
            }

            StringBuilder content = new StringBuilder();

            for (LabelDto l : labels) {

                double x_center = (l.getX() + l.getWidth() / 2.0) / W;
                double y_center = (l.getY() + l.getHeight() / 2.0) / H;
                double w_norm = (double) l.getWidth() / W;
                double h_norm = (double) l.getHeight() / H;

                int classId;
                String eye = l.getEyeSide().toUpperCase();

                if ("LEFT_EYE".equals(eye))
                    classId = 0;
                else if ("RIGHT_EYE".equals(eye))
                    classId = 1;
                else
                    classId = 2;

                content.append(String.format("%d %.6f %.6f %.6f %.6f\n",
                        classId, x_center, y_center, w_norm, h_norm));
            }

            String fileName = "img_" + imgDto.getId();

            Path imgOut = Paths.get(targetPath + "images/" + fileName + ".jpg");
            Path labelOut = Paths.get(targetPath + "labels/" + fileName + ".txt");

            Files.createDirectories(imgOut.getParent());
            Files.createDirectories(labelOut.getParent());

            Files.copy(sourceFile.toPath(), imgOut, StandardCopyOption.REPLACE_EXISTING);
            Files.write(labelOut, content.toString().getBytes());

            System.out.println("Saved: " + fileName);

            return true;

        } catch (Exception e) {
            System.out.println("ERROR SAVE IMAGE: " + imgDto.getId());
            e.printStackTrace();
            return false;
        }
    }

    private File buildImageFile(OriginalImageDto imgDto) {

        String path = imgDto.getImagePath();

        if (path.startsWith("/")) {
            path = path.substring(1);
        }

        File file = new File(DATA_ROOT + path);

        System.out.println("Load: " + file.getAbsolutePath());

        return file;
    }

    private void writeYamlConfig(String path) throws IOException {

        String yaml = "path: " + path.replace("\\", "/") + "\n" +
                "train: train/images\n" +
                "val: val/images\n" +
                "nc: 3\n" +
                "names: ['left_eye', 'right_eye', 'unknown']";

        Files.write(Paths.get(path + "data.yaml"), yaml.getBytes());

        System.out.println("YAML CREATED");
    }
}