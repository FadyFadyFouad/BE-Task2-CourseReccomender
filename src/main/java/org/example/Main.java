package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        CourseService service = context.getBean(CourseService.class);
        System.out.println("Recommended Courses:");
        for (Course course : service.getRecommendedCourses()) {
            System.out.println("- " + course.getName());
        }
    }
}