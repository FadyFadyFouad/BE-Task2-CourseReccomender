package org.example.service.retrieval;

import org.example.dto.CourseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service("restRetrieval")
public class RestCourseRetrieval implements CourseRetrievalStrategy {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${mock.rest.url}") // e.g., http://localhost:8081/mock/courses
    private String restMockUrl;

    @Override
    public List<CourseDTO> retrieveCourses() {
        ResponseEntity<CourseDTO[]> response = restTemplate.getForEntity(restMockUrl, CourseDTO[].class);
        return Arrays.asList(response.getBody());
    }
}
