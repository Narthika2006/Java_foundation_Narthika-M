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

    public int getIdByName(String name) {
        String sql = "select id from learner where name = ?";
        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            ResultSet rst = pst.executeQuery();
            while (rst.next()) {
                return rst.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LearnerCourseDto> getEnrolledCourses() throws SQLException {
        String sql = """
                select l.name as learner_name , c.name as enrolled_course,lc.date_of_enroll as enrolled_date 
                from learner l
                     join learner_course lc on l.id = lc.learner_id 
                      join course c on lc.course_id = c.id;""";
        List<LearnerCourseDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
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

    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() {
        List<CourseInstructorStatDto> list = new ArrayList<>();
        String sql = """
                select i.name,count(c.id) as "num_of_courses" from course c join instructor i
                on c.instructor_id = i.id group by i.name ;""";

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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }


    public void enrollcourses(int learnerId, int courseId, double amount, String coupon) {
        String sql = "{call enroll_course(?,?,?,?)}";
        try (Connection con = DBConnection.dbConnect()) {
            CallableStatement cst = con.prepareCall(sql);
            cst.setInt(1, learnerId);
            cst.setInt(2, courseId);
            cst.setDouble(3, amount);
            cst.setString(4, coupon);
            cst.executeUpdate();

            System.out.println("The Course Enrollment Successfull");


        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    public void updateLearner(int id, String u_name, double u_amount) throws SQLException {
        if (!isLearnerExists(id)) return;
        String sql1 = "update learner set name = ? where id = ?";
        String sql2 = "update learner_course set amount_paid = ? , discount = ? * 0.10 where learner_id = ?";
        Connection con = DBConnection.dbConnect();
        try {
            con.setAutoCommit(false);
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setString(1, u_name);
            pst1.setInt(2, id);
            int rows = pst1.executeUpdate();
            if (rows < 1) {
                throw new SQLException("Learner not found");
            }
            PreparedStatement pst2 = con.prepareStatement(sql2);
            pst2.setDouble(1, u_amount);
            pst2.setDouble(2, u_amount);
            pst2.setInt(3, id);
            pst2.executeUpdate();
            con.commit();
            IO.println("Records Updated Successfully");

        } catch (SQLException e) {
            con.rollback();
            e.printStackTrace();
        }

    }

    public boolean isLearnerExists(int learnerId) {
        String sql = "select 1 from learner where id = ?";
        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, learnerId);
            ResultSet rst = pst.executeQuery();
            return rst.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }
}
