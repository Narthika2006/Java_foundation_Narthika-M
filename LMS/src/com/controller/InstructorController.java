
package com.controller;

import com.dao.InstructorDAO;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorCourseDto;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class InstructorController {

    Scanner sc = new Scanner(System.in);
    InstructorDAO instructorDAO = new InstructorDaoImpl();

    public void process() {

        while (true) {
            IO.println("--------Instructor DashBoard---------");
            IO.println("1 Show Instructor Courses");
            IO.println("2 Edit Instructor Profile");
            IO.println("3 Logout");
            IO.println("Enter Option :");

            int option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    IO.println("Show Instructor Courses");
                    try {
                        IO.println("Enter Instructor Id");
                        int id =sc.nextInt();
                        List<InstructorCourseDto> list = instructorDAO.instructorCourseDetails(id);
                        list.forEach(System.out::println);
                    }catch(SQLException e){
                        e.printStackTrace();
                    }
                    break;

                }

                case 2 -> {
                    IO.println("1 Edit Instructor Email");
                    IO.println("2 Edit Instructor Contact");
                    IO.println("Enter option :");

                    int op = sc.nextInt();

                    switch (op) {
                        case 1 -> {
                            try{
                                IO.println("Editing Email");
                                IO.println("Enter Instructor Id");
                                int id =sc.nextInt();
                                IO.println("Enter New email to be updated");
                                String u_email = sc.next();
                                instructorDAO.updateEmail(id,u_email);
                            }catch(SQLException e){
                                IO.println("Email cannot be updated");
                                e.printStackTrace();
                            }

                        }
                        case 2 -> {
                            try{
                            IO.println("Editing Contact");
                            IO.println("Enter Instructor Id");
                            int id =sc.nextInt();
                            IO.println("Enter New email to be updated");
                            String u_contact = sc.next();
                            instructorDAO.updateContact(id,u_contact);
                        }catch (SQLException e){
                                IO.println("Contact not updated");
                                e.printStackTrace();
                            }
                        }
                        default -> {
                            IO.println("Invalid Input");
                        }
                    }
                }

                case 3 -> {
                    return;
                }

                default -> IO.println("Invalid Input");
            }
        }
    }
}
