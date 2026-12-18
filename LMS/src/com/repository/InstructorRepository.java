
package com.repository;

import com.dto.InstructorCourseDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {

    public boolean isInstructorExists(int id) throws SQLException {
        String sql = "select 1 from instructor where id = ?";

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rst = pst.executeQuery();
            return rst.next();
        }
    }

    public List<InstructorCourseDto> instructorCourseDetails(int id) throws SQLException {

        List<InstructorCourseDto> list = new ArrayList<>();

        if (!isInstructorExists(id)) {
            IO.println("Instructor does not exist");
            return list;
        }

        String sql = """
                select i.id as instructor_id,
                       i.name as instructor_name,
                       c.name as course_name,
                       c.fee as Course_fee
                from instructor i
                join course c on i.id = c.instructor_id
                where i.id = ?;
                """;

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rst = pst.executeQuery();

            while (rst.next()) {
                InstructorCourseDto dto = new InstructorCourseDto(
                        rst.getString("instructor_name"),
                        rst.getString("course_name"),
                        rst.getDouble("Course_fee")
                );

                list.add(dto);
            }
        }

        return list;
    }

    public void updateEmail(int id, String u_email) throws SQLException {

        if (!isInstructorExists(id)) {
            IO.println("Instructor does not exist");
            return;
        }

        if (u_email == null || u_email.isBlank() || !u_email.contains("@")) {
            IO.println("Invalid Email");
            return;
        }

        String sql = """
                update instructor i
                join contact c on i.contact_id = c.id
                set c.main_email = ?
                where i.id = ?;
                """;

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, u_email);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                IO.println("Email Updated Successfully");
            } else {
                IO.println("Email not updated");
            }
        }
    }

    public void updateContact(int id, String u_contact) throws SQLException {

        if (!isInstructorExists(id)) {
            IO.println("Instructor does not exist");
            return;
        }

        if (u_contact == null || u_contact.isBlank()) {
            IO.println("Invalid Contact Number");
            return;
        }

        String sql = """
                update instructor i
                join contact c on i.contact_id = c.id
                set c.primary_contact = ?
                where i.id = ?;
                """;

        try (Connection con = DBConnection.dbConnect()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, u_contact);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                IO.println("Contact Updated Successfully");
            } else {
                IO.println("Contact not updated");
            }
        }
    }
}
