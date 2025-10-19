package org.example;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@Tag(name = "Courses", description = "Course management endpoints")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/recommended")
    public List<Course> getRecommendedCourses() {
        return courseService.getRecommendedCourses();
    }

    @PostMapping
    public String addCourse(@RequestBody Course course) {
        try {
            courseService.addCourse(course);
            return "Course added successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @PutMapping("/{id}")
    public String updateCourse(@PathVariable int id, @RequestBody Course course) {
        try {
            course.setId(id);
            courseService.updateCourse(course);
            return "Course updated successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @GetMapping("/{id}")
    public List<Course> viewCourse(@PathVariable int id) {
        try {
            return courseService.viewCourse(id);
        } catch (Exception e) {
            return List.of();
        }
    }

    @GetMapping("/by-name/{name}")
    public List<Course> viewCourseByName(@PathVariable String name) {
        try {
            return courseService.viewCourse(name);
        } catch (Exception e) {
            return List.of();
        }
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable int id) {
        try {
            courseService.deleteCourse(id);
            return "Course deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
