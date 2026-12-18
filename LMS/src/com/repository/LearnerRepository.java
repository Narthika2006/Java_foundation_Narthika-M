
package com.repository;

import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LearnerRepository {



    // Get Learner ID using User ID
    public int getLearnerIdByUserId(int userId) throws SQLException {
        String sql = "select id from learner where user_id = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, userId);
            ResultSet rst = pst.executeQuery();

            if (rst.next()) {
                return rst.getInt("id");
            }

            throw new SQLException("Learner does not exist");
        }
    }

    // Get ID By Name
    public int getIdByName(String name) throws SQLException {
        String sql = "select id from learner where name = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            ResultSet rst = pst.executeQuery();

            if (rst.next()) {
                int id = rst.getInt(1);

                if (rst.next()) {
                    throw new SQLException("Multiple learners found with same name");
                }

                return id;
            }

            throw new SQLException("Learner does not exist");
        }
    }

    // View Enrolled Courses
    public List<LearnerCourseDto> getEnrolledCourses(int learnerId)
            throws SQLException {

        if (!isLearnerExists(learnerId)) {
            throw new SQLException("Learner does not exist");
        }

        String sql = """
                select l.name as learner_name,
                       c.name as enrolled_course,
                       lc.date_of_enroll as enrolled_date
                from learner l
                join learner_course lc on l.id = lc.learner_id
                join course c on lc.course_id = c.id
                where l.id = ?;
                """;

        List<LearnerCourseDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, learnerId);
            ResultSet rst = pst.executeQuery();

            while (rst.next()) {
                LearnerCourseDto dto = new LearnerCourseDto(
                        rst.getString("learner_name"),
                        rst.getString("enrolled_course"),
                        rst.getTimestamp("enrolled_date").toLocalDateTime()
                );

                list.add(dto);
            }
        }

        return list;
    }

    // View Courses By Instructor V2
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2()
            throws SQLException {

        List<CourseInstructorStatDto> list = new ArrayList<>();

        String sql = """
                select i.name, count(c.id) as num_of_courses
                from course c
                join instructor i on c.instructor_id = i.id
                group by i.id, i.name;
                """;

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rst = pst.executeQuery();

            while (rst.next()) {
                CourseInstructorStatDto dto = new CourseInstructorStatDto(
                        rst.getString(1),
                        rst.getInt(2)
                );

                list.add(dto);
            }
        }

        return list;
    }

    // Enroll Courses
    public void enrollcourses(int learnerId, int courseId,
                              double amount, String coupon)
            throws SQLException {

        if (!isLearnerExists(learnerId)) {
            throw new SQLException("Learner does not exist");
        }

        if (!isCourseExists(courseId)) {
            throw new SQLException("Course does not exist");
        }

        if (isAlreadyEnrolled(learnerId, courseId)) {
            throw new SQLException("Learner already enrolled in this course");
        }

        if (amount <= 0) {
            throw new SQLException("Amount must be greater than zero");
        }

        String sql = "{call enroll_course(?,?,?,?)}";

        try (Connection con = DBConnection.dbConnect()) {
            CallableStatement cst = con.prepareCall(sql);
            cst.setInt(1, learnerId);
            cst.setInt(2, courseId);
            cst.setDouble(3, amount);
            cst.setString(4, coupon);

            cst.execute();

            System.out.println("The Course Enrollment Successful");
        }
    }

    // Update Learner
    public void updateLearner(int id, String u_name)
            throws SQLException {

        if (!isLearnerExists(id)) {
            throw new SQLException("Learner does not exist");
        }

        if (u_name == null || u_name.isBlank()) {
            throw new SQLException("Learner name cannot be empty");
        }

        String sql = "update learner set name = ? where id = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, u_name.trim());
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows < 1) {
                throw new SQLException("Learner details not updated");
            }

            System.out.println("Records Updated Successfully");
        }
    }

    public boolean isLearnerExists(int learnerId) throws SQLException {
        String sql = "select 1 from learner where id = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, learnerId);
            ResultSet rst = pst.executeQuery();

            return rst.next();
        }
    }

    // Check Course Exists
    public boolean isCourseExists(int courseId) throws SQLException {
        String sql = "select 1 from course where id = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, courseId);
            ResultSet rst = pst.executeQuery();

            return rst.next();
        }
    }

    // Check Already Enrolled
    public boolean isAlreadyEnrolled(int learnerId, int courseId)
            throws SQLException {

        String sql = """
                select 1 from learner_course
                where learner_id = ? and course_id = ?
                """;

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, learnerId);
            pst.setInt(2, courseId);
            ResultSet rst = pst.executeQuery();

            return rst.next();
        }
    }

}
