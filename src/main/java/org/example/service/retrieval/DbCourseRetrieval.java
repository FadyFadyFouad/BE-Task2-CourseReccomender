package org.example.service.retrieval;

import org.example.dto.CourseDTO;
import org.example.mapper.CourseMapper;
import org.example.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("dbRetrieval")
public class DbCourseRetrieval implements CourseRetrievalStrategy {

    @Autowired
    private CourseRepository courseRepo;
    @Autowired
    private CourseMapper mapper;

    @Override
    public List<CourseDTO> retrieveCourses() {
        return courseRepo.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }
}
