package com.dto;

public record LearnerDto(
        int learner_id,
        String learner_name,
        String username,
        String email,
        String city
) {
}
