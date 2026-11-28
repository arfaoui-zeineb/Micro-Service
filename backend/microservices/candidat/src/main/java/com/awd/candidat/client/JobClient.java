package com.awd.candidat.client;

import com.awd.candidat.dto.JobDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Atelier OpenFeign : client HTTP declaratif vers le microservice Job (port 8082).
 */
@FeignClient(name = "job-service", url = "http://localhost:8082")
public interface JobClient {

    @GetMapping("/api/jobs")
    List<JobDTO> findAll();

    @GetMapping("/api/jobs/{id}")
    JobDTO findById(@PathVariable("id") Long id);
}
