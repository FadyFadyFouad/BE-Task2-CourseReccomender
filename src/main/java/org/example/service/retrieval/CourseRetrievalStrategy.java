package org.example.service.retrieval;

import org.example.dto.CourseDTO;

import java.util.List;

public interface CourseRetrievalStrategy {
    List<CourseDTO> retrieveCourses();
}
