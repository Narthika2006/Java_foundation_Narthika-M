package com.dao.impl;

import com.dao.AuthDao;
import com.dto.InstructorDetailsDto;
import com.entity.Instructor;
import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.repository.AuthRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {
    AuthRepository authRepository = new AuthRepository();

    @Override
    public Role login(String userName, String password) throws InvalidCredentialsException {

               Role role = authRepository.login(userName,password);
               return role;

    }

    @Override
    public void signup(Learner learner)  {
        try {
            authRepository.signUp(learner);
        } catch (SQLException e) {
           IO.println("Problem in signing up ,contact Admin");
        }

    }

    @Override
    public InstructorDetailsDto instructorSignUp(Instructor instructor) {
        try{
            return authRepository.instructorSignUp(instructor);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }



}

