package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface LearnerDAO {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<CourseInstructorStatDto> viewCoursesByInstructorV2();

    Map<String, List<LearnerCourseDto>> viewEnrolledCourses();

    int getIdByName(String name);

    void enrollcourses(int learnerId, int courseId, double amount, String coupon);

    void updateLearner(int id, String u_name, double u_amount) throws SQLException;
}
