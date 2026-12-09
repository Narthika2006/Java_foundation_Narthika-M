package com.dto;

public record InstructorDetailsDto(
        int instructor_id,
        String instructor_name,
        double salary,
        String username,
        String password,
        String department
) {
}
