package com.dto;

public record CourseDto(
        int courseId,
        String courseName,
        double fee,
        String InstructorName,
        String departmentName
) {

}
