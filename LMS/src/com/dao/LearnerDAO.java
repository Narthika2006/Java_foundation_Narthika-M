
package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface LearnerDAO {

    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<CourseInstructorStatDto> viewCoursesByInstructorV2() throws SQLException;

    Map<String, List<LearnerCourseDto>> viewEnrolledCourses(int learnerId) throws SQLException;

    int getLearnerIdByUserId(int userId) throws SQLException;

    int getIdByName(String name) throws SQLException;

    void enrollcourses(int learnerId, int courseId, double amount, String coupon) throws SQLException;

    void updateLearner(int id, String u_name) throws SQLException;

    boolean isLearnerExists(int learnerId) throws SQLException;

    boolean isCourseExists(int courseId) throws SQLException;

    boolean isAlreadyEnrolled(int learnerId, int courseId) throws SQLException;
}
