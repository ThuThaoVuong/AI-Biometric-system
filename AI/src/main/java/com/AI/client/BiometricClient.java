package com.AI.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AI.dto.LabelDto;
import com.AI.dto.OriginalImageDto;

@FeignClient(name = "biometric-service", url = "http://localhost:8080/api/biometric")
public interface BiometricClient {

    @GetMapping("/original/batch")
    List<OriginalImageDto> getImages(@RequestParam("ids") String ids);

    @GetMapping("/label/batch-labels")
    List<LabelDto> getLabels(@RequestParam("imageIds") String imageIds);
}
