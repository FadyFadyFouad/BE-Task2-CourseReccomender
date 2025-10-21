package org.example;
import org.example.models.Course;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import java.util.List;

@Primary
@Component
public class CourseOneRecommender implements CourseRecommender {
    @Override
    public List<Course> recommendedCourses() {
        return List.of(
                new Course("Course1 First Course"),
                new Course("Course1 Second Course")
        );
    }
}
