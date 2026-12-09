package com.dao;

import com.entity.Instructor;
import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.dto.InstructorDetailsDto;

public interface AuthDao {
    Role login(String userName, String password) throws InvalidCredentialsException;
    void signup(Learner learner) ;


    InstructorDetailsDto instructorSignUp(Instructor instructor);
}
