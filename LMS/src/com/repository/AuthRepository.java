package com.repository;

import com.dto.InstructorDetailsDto;
import com.entity.Instructor;
import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthRepository {
    public Role login(String username, String password) {
        try {
            Connection con = DBConnection.dbConnect();
            String sql = "{CALL login(?,?,?)}";

            CallableStatement callableStatement = con.prepareCall(sql);
            callableStatement.setString(1, username);
            callableStatement.setString(2, password);

            callableStatement.registerOutParameter(3, Types.VARCHAR);

            callableStatement.execute();
            String role = callableStatement.getString(3);
            if (role == null) {
                throw new InvalidCredentialsException("Invalid Credentials");
            }
            String formattedRole = role.toUpperCase();
            return Role.valueOf(formattedRole);

        } catch (SQLException e) {
            //e.printStackTrace();
            throw new InvalidCredentialsException("Invalid Credentials");
        }
    }

    public void signUp(Learner learner) throws SQLException{
        Connection con = DBConnection.dbConnect();
        try{
            con.setAutoCommit(false);

            String sql = "insert into user(username,password,role,is_active) values(?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            pst.setString(1,learner.getUser().getUsername());
            pst.setString(2,learner.getUser().getPassword());
            pst.setString(3,learner.getUser().getRole().toString());
            pst.setBoolean(4,learner.getUser().isActive());
            pst.executeUpdate();

            ResultSet res = pst.getGeneratedKeys(); // here res is -1
            res.next();//this points to 0 now
            long userId = res.getInt(1);


            sql = "insert into contact(primary_contact,main_email) values(?,?)";
           pst = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
           pst.setString(1,learner.getContact().getPrimaryContact());
           pst.setString(2,learner.getContact().getPrimaryEmail());
           pst.executeUpdate();
           res = pst.getGeneratedKeys();
           res.next();
           long contactId = res.getInt(1);

           sql = "insert into learner(name,contact_id,user_id) values(?,?,?)";
           pst = con.prepareStatement(sql);
           pst.setString(1,learner.getName());
           pst.setLong(2,contactId);
           pst.setLong(3,userId);

           pst.executeUpdate();
           con.commit();

        } catch (SQLException e) {
            con.rollback();
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());

        }

    }


    public InstructorDetailsDto instructorSignUp(Instructor instructor) {

        Connection con = DBConnection.dbConnect();

        try {
            con.setAutoCommit(false);

            // STEP 1: Insert into user
            String sql = "INSERT INTO user(username,password,role,is_active) VALUES(?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            pst.setString(1, instructor.getUser().getUsername());
            pst.setString(2, instructor.getUser().getPassword());
            pst.setString(3, instructor.getUser().getRole().toString());
            pst.setBoolean(4, instructor.getUser().isActive());

            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();

            if (!rs.next()) {
                throw new SQLException("User ID not generated");
            }

            long userId = rs.getLong(1);
            rs.close();
            pst.close();

            // STEP 2: Insert into contact
            sql = "INSERT INTO contact(primary_contact,main_email) VALUES(?,?)";

            pst = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            pst.setString(1, instructor.getContact().getPrimaryContact());
            pst.setString(2, instructor.getContact().getPrimaryEmail());

            pst.executeUpdate();

            rs = pst.getGeneratedKeys();

            if (!rs.next()) {
                throw new SQLException("Contact ID not generated");
            }

            long contactId = rs.getLong(1);

            rs.close();
            pst.close();

// STEP 3: Insert into instructor
            sql = "INSERT INTO instructor(name,salary,user_id,contact_id) VALUES(?,?,?,?)";

            pst = con.prepareStatement(sql);

            pst.setString(1, instructor.getName());
            pst.setDouble(2, instructor.getSalary());
            pst.setLong(3, userId);
            pst.setLong(4, contactId);

            pst.executeUpdate();

            pst.close();

            // STEP 4: Get instructor ID
            // Assuming instructor ID is auto-incremented
            sql = "SELECT id FROM instructor WHERE user_id = ?";

            pst = con.prepareStatement(sql);
            pst.setLong(1, userId);

            rs = pst.executeQuery();

            if (!rs.next()) {
                throw new SQLException("Instructor ID not found");
            }

            long instructorId = rs.getLong("id");

            rs.close();
            pst.close();

            con.commit();

            // STEP 5: Fetch instructor details
            return getInstructor(instructorId);

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            throw new RuntimeException(e);

        } finally {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    private InstructorDetailsDto getInstructor(long instructorId) {

        String sql = "{CALL get_instructor(?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setLong(1, instructorId);

            try (ResultSet rs = cst.executeQuery()) {

                if (rs.next()) {

                    return new InstructorDetailsDto(
                            rs.getInt("instructor_id"),
                            rs.getString("instructor_name"),
                            rs.getDouble("salary"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("department")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }



}
/*insert into user(username,password, role, is_active) values (p_username, p_password, 'LEARNER', true);
    SET v_user_id = last_insert_id(); -- the id that DB will use to insert user is now in v_user_id
    insert into contact(primary_contact, main_email) values (p_primary_contact, p_main_email);
    SET v_contact_id = last_insert_id(); -- the id that DB will use to insert contact is now in v_contact_id
    insert into learner(name,user_id,contact_id) values (p_learner_name, v_user_id, v_contact_id);
    */
