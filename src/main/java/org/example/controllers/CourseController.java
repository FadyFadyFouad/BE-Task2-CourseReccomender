package org.example.controllers;

import org.example.dto.CourseDTO;
import org.example.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<String> addCourse(@RequestBody CourseDTO dto) {
        courseService.addCourse(dto);
        return ResponseEntity.ok("Course added");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourse(@PathVariable int id, @RequestBody CourseDTO dto) {
        dto.setId(id);
        courseService.updateCourse(dto);
        return ResponseEntity.ok("Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/{id}")
    public CourseDTO getCourse(@PathVariable int id) {
        return courseService.getCourseById(id);
    }

    @GetMapping("/by-name/{name}")
    public List<CourseDTO> getCoursesByName(@PathVariable String name) {
        return courseService.getCoursesByName(name);
    }

    @GetMapping
    public Page<CourseDTO> getAllCourses(@RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "5") int size) {
        return courseService.getAllCourses(page, size);
    }
}
