package org.example;

import org.example.config.AppConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

//        System.out.println("Recommended Courses:");
//        for (Course course : service.getRecommendedCourses()) {
//            System.out.println("- " + course.getName());
//        }


//        Author author = new Author(1, "Fady Fahim", "ffahim@sumerge.com", "16/08/2001");
//        Course newCourse = new Course(6,"Test2","Test Course2", 4, author);
//        try {
//            service.addCourse(newCourse);
//        } catch (Exception e) {
//            System.out.println("Error!");
//        }
//        newCourse.setCredit(7);
//        try {
//            service.updateCourse(newCourse);
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//
//        try {
//
//            System.out.println("Course number 6: " + service.viewCourse(6).get(0).getName());
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        try {
//
//            System.out.println("Spring JDBC Course Description: " + service.viewCourse("Spring JDBC").get(0).getDescription());
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        try {
//            List<Course> res = service.viewCoursesByCredit(4);
//            System.out.println("ID\tName\tDescription\tCredits");
//            for (Course current : res) {
//                System.out.println(current.getId() + "\t" + current.getName() + "\t" + current.getDescription() + "\t" + current.getCredit());
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        List<Course> res = null;
//        try {
//            res = service.viewCoursesByCredit(4);
//            for (Course r : res){
//                service.deleteCourse(r.getId());
//            }
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }

    }
}