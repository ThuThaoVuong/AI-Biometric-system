package com.Biometric.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Biometric.dto.LabelDTO;
import com.Biometric.entity.*;
import com.Biometric.repository.*;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LabelService {

    private final LabelRepository labelRepository;
    private final OriginalImageRepository originalRepository;

    public List<Label> findByOriginalImageId(Long originalImageId) {
        return labelRepository.findByOriginalImageId(originalImageId);
    }

    @Transactional
    public List<Label> saveAllLabels(List<Label> labels) throws Exception {

        List<Label> result = new ArrayList<>();

        for (Label l : labels) {

            // lấy ảnh gốc
            OriginalImage ori = originalRepository.findById(l.getOriginalImage().getId())
                    .orElseThrow(() -> new Exception("Không tìm thấy ảnh gốc"));

            l.setOriginalImage(ori);

            if (l.getId() != null) {
                // UPDATE
                Label existing = labelRepository.findById(l.getId())
                        .orElseThrow(() -> new Exception("Không tìm thấy label"));

                existing.setEyeSide(l.getEyeSide());
                existing.setX(l.getX());
                existing.setY(l.getY());
                existing.setWidth(l.getWidth());
                existing.setHeight(l.getHeight());
                existing.setAdminId(l.getAdminId());

                result.add(labelRepository.save(existing));

            } else {
                // CREATE
                result.add(labelRepository.save(l));
            }

            //  update trạng thái ảnh
            if (!ori.isProcessed()) {
                ori.setProcessed(true);
                originalRepository.save(ori);
            }
        }

        return result;
    }


    public List<LabelDTO> findByImageIds(List<Long> ids) {
        return labelRepository.findByOriginalImageIdIn(ids).stream()
            .map(l -> {
                LabelDTO dto = new LabelDTO();
                dto.setId(l.getId());
                dto.setOriginalImageId(l.getOriginalImage().getId());
                dto.setX(l.getX());
                dto.setY(l.getY());
                dto.setWidth(l.getWidth());
                dto.setHeight(l.getHeight());
                dto.setEyeSide(l.getEyeSide());
                return dto;
            })
            .toList();
    }

}