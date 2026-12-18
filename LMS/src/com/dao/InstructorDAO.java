package com.dao;

import com.dto.InstructorCourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface InstructorDAO {
    public List<InstructorCourseDto> instructorCourseDetails(int id) throws SQLException;

    void updateEmail(int id,String u_email) throws SQLException;

    void updateContact(int id,String u_contact) throws SQLException;

}
