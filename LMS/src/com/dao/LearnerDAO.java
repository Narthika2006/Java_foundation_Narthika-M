package com.dao;

import com.dto.CourseDto;
import com.dto.LearnerCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDAO {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    Map<String, List<LearnerCourseDto>> viewEnrolledCourses();
}
