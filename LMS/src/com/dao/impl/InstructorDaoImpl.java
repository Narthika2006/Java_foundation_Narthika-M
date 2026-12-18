package com.dao.impl;

import com.dao.InstructorDAO;
import com.dto.InstructorCourseDto;
import com.repository.InstructorRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InstructorDaoImpl  implements InstructorDAO {
    InstructorRepository instructorRepository = new InstructorRepository();
    @Override
    public List<InstructorCourseDto> instructorCourseDetails(int id) throws SQLException {
        return instructorRepository.instructorCourseDetails(id);
    }

    @Override
    public void updateEmail(int id,String u_email) throws SQLException {
        instructorRepository.updateEmail(id,u_email);
    }

    @Override
    public void updateContact(int id,String u_contact) throws SQLException {
      instructorRepository.updateContact(id,u_contact);
    }
}
