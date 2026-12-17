package com.dao;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;

public interface AdminDAO {
    List<CourseDto> getCourseInfo();

    List<LearnerDto> getLearnerInfo();

    List<InstructorDto> getInstructorInfo();


    List<CourseDto> getCourseInfoByDepartment();

    List<CourseDto> getCoursesInfoWithSorting();

    void deleteLearner(int learnerId);
}
