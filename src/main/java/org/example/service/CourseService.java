package org.example.service;

import org.example.dto.CourseDTO;
import org.example.mapper.CourseMapper;
import org.example.models.Author;
import org.example.models.Course;
import org.example.repositories.AuthorRepository;
import org.example.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    private AuthorRepository authorRepo;

    @Autowired
    private CourseMapper courseMapper;

    public void addCourse(CourseDTO dto) {
        Course course = courseMapper.toEntity(dto);
        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
        course.setAuthor(author);
        courseRepo.save(course);
    }

    public void updateCourse(CourseDTO dto) {
        Course existing = courseRepo.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Course not found"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setCredit(dto.getCredit());
        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
        existing.setAuthor(author);
        courseRepo.save(existing);
    }

    public void deleteCourse(int id) {
        courseRepo.deleteById(id);
    }

    public List<CourseDTO> getCoursesByName(String name) {
        return courseRepo.findByName(name).stream()
                .map(courseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CourseDTO getCourseById(int id) {
        return courseRepo.findById(id)
                .map(courseMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public Page<CourseDTO> getAllCourses(int page, int size) {
        Page<Course> pageCourses = courseRepo.findAll(PageRequest.of(page, size));
        return pageCourses.map(courseMapper::toDTO);
    }
}
