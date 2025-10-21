package org.example;

import org.example.models.Course;

import java.util.List;

public interface CourseRecommender {
    List<Course> recommendedCourses();
}
