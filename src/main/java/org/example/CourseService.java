package org.example;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final String url = "jdbc:mysql://localhost:3306/courses_app";
    private final String username = "root";
    private final String password = "";
    private final CourseRecommender courseRecommender;
    private Connection con = DriverManager.getConnection(url,username,password);

//    public CourseService(@Qualifier("courseTwoRecommender") CourseRecommender courseRecommender) {
    public CourseService (CourseRecommender courseRecommender) throws Exception {
        this.courseRecommender = courseRecommender;
    }

    public List<Course> getRecommendedCourses() {
        return courseRecommender.recommendedCourses();
    }

    public void addCourse(Course course) throws Exception{
        String SQLStatement = "INSERT INTO `course`(`name`, `description`, `credit`, `author_id`) VALUES (?,?,?,?)";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setString(1, course.getName());
        st.setString(2, course.getDescription());
        st.setInt(3, course.getCredit());
        st.setInt(4, course.getAuthor().getId());
        st.execute();
    }

    public void updateCourse (Course course) throws Exception{
        String SQLStatement = "UPDATE `course` SET `name`=?,`description`=?,`credit`=?,`author_id`=? WHERE `id` =?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setString(1, course.getName());
        st.setString(2, course.getDescription());
        st.setInt(3, course.getCredit());
        st.setInt(4, course.getAuthor().getId());
        st.setInt(5, course.getId());
        st.execute();
    }

    public List<Course> viewCourse(Course course) throws Exception{
        String SQLStatement = "SELECT * FROM course WHERE `id`=?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setInt(1, course.getId());
        ResultSet res = st.executeQuery();
        List<Course> result = new ArrayList<>();
        while (res.next()){
            result.add(new Course(res.getInt(1), res.getString(2), res.getString(3), res.getInt(4), null));
        }
        return result;
    }

    public List<Course> viewCourse(int id) throws Exception{
        String SQLStatement = "SELECT * FROM course WHERE `id`=?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setInt(1, id);
        ResultSet res = st.executeQuery();
        List<Course> result = new ArrayList<>();
        while (res.next()){
            result.add(new Course(res.getInt(1), res.getString(2), res.getString(3), res.getInt(4), null));
        }
        return result;
    }

    public List<Course> viewCourse(String name) throws Exception{
        String SQLStatement = "SELECT * FROM course WHERE `name`=?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setString(1, name);
        ResultSet res = st.executeQuery();
        List<Course> result = new ArrayList<>();
        while (res.next()){
            result.add(new Course(res.getInt(1), res.getString(2), res.getString(3), res.getInt(4), null));
        }
        return result;
    }

    public List<Course> viewCoursesByCredit(int credits) throws Exception{
        String SQLStatement = "SELECT * FROM course WHERE `credit`=?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setInt(1, credits);
        ResultSet res = st.executeQuery();
        List<Course> result = new ArrayList<>();
        while (res.next()){
            result.add(new Course(res.getInt(1), res.getString(2), res.getString(3), res.getInt(4), null));
        }
        return result;
    }

    public void deleteCourse(int id) throws Exception{
        String SQLStatement = "DELETE FROM `course` WHERE `id`=?";
        PreparedStatement st = con.prepareStatement(SQLStatement);
        st.setInt(1, id);
        st.execute();
    }
}