package org.example;
import org.example.models.Course;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CourseTwoRecommender implements CourseRecommender{
    @Override
    public List<Course> recommendedCourses() {
        return List.of(
                new Course("Course2 First Course"),
                new Course("Course2 Second Course")
        );
    }
}
