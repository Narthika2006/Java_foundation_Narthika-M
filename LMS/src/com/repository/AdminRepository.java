package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerCourseDto;
import com.dto.LearnerDto;
import com.entity.Instructor;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {
    LearnerRepository learnerRepository = new LearnerRepository();
     public List<CourseDto> getCourseInfo(){

         List<CourseDto> list = new ArrayList<>();
         try(Connection con =DBConnection.dbConnect()){
             String sql = """ 
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                     """;
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rst = pst.executeQuery();
             while(rst.next()){
                 CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                         rst.getString("course_name"),
                         rst.getDouble("fee"),
                         rst.getString("instructor_name"),
                         rst.getString("department_name")
                 );
                 list.add(dto);
             }
         } catch (SQLException e) {
             IO.println("Operation denied");
             e.printStackTrace();
         }
         return list;
     }


    public List<LearnerDto> getLearnerInfo() {
       List<LearnerDto> list = new ArrayList<>();
     String sql = """
             select l.id as learner_id,
                    l.name as learner_name,
                    u.username as username,
                    c.primary_contact as email,
                    coalesce(a.city,'Not Provided') as city
             from learner l join user u on l.user_id = u.id
             join contact c on l.contact_id = c.id
             left join address a on l.address_id = a.id
             """;
       try(Connection con = DBConnection.dbConnect()){
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rst = pst.executeQuery();

        while(rst.next()){
            LearnerDto dto = new LearnerDto(
                    rst.getInt("learner_id"),
                    rst.getString("learner_name"),
                    rst.getString("username"),
                    rst.getString("email"),
                    rst.getString("city")
            );

            list.add(dto);
        }

       } catch (SQLException e) {
           System.out.println("Operation denied");
           e.printStackTrace();
       }
       return list;

    }

    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> list = new ArrayList<>();
        String sql = """
                select i.id as instructor_id,
                       i.name as instructor_name,
                       i.salary as salary,
                       u.username as username,
                       d.name as department_name,
                       c.main_email as email
                from instructor i join user u on i.user_id = u.id
                join contact c on i.contact_id = c.id
                join department d on i.department_id = d.id
                """;
        try(Connection con = DBConnection.dbConnect()){
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rst = pst.executeQuery();
            while(rst.next()){
                InstructorDto dto = new InstructorDto(
                        rst.getInt("instructor_id"),
                        rst.getString("instructor_name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("department_name"),
                        rst.getString("email")

                );
                list.add(dto);
            }
        } catch (SQLException e) {
           System.out.println("Operation denied");
        }
       return list;
    }


    public void deleteLearner(int learnerId) {

         if(!learnerRepository.isLearnerExists(learnerId)){
             IO.println("Learner Not Exists");
             return;
         }
        String sql = "delete from learner where id = ?";

        try(Connection con = DBConnection.dbConnect()){
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,learnerId);
            int rows = pst.executeUpdate();


                IO.println("Learner Deleted Successfully");

        }catch (SQLException e){
            e.printStackTrace();
            IO.println("Learner not deleted check learner already exists");
        }
    }
}


