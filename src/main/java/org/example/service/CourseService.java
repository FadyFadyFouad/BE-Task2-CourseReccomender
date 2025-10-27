package org.example.service;

import org.example.dto.CourseDTO;
import org.example.exceptions.ResourceNotFoundException;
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
        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + dto.getAuthorId()));
        Course course = courseMapper.toEntity(dto);
        course.setAuthor(author);
        courseRepo.save(course);
    }

    public void updateCourse(CourseDTO dto) {
        Course existing = courseRepo.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + dto.getId()));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setCredit(dto.getCredit());

        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + dto.getAuthorId()));

        existing.setAuthor(author);
        courseRepo.save(existing);
    }

    public void deleteCourse(int id) {
        if (!courseRepo.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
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
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Page<CourseDTO> getAllCourses(int page, int size) {
        Page<Course> pageCourses = courseRepo.findAll(PageRequest.of(page, size));
        return pageCourses.map(courseMapper::toDTO);
    }
}
