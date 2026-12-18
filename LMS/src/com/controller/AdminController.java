package com.controller;

import com.dao.AdminDAO;
import com.dao.AuthDao;
import com.dao.InstructorDAO;
import com.dao.impl.AdminDaoImpl;
import com.dao.impl.AuthDaoImpl;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDetailsDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.exception.InvalidCredentialsException;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDAO adminDAO = new AdminDaoImpl();
    AuthController authController=new AuthController();

    public void process() throws SQLException {

        while (true) {  // ADMIN MENU

            System.out.println("----------ADMIN----------");
            System.out.println("1 to onboard instructor");
            System.out.println("2 to view course info");
            System.out.println("3 to view learner info");
            System.out.println("4 to view instructor info");
            System.out.println("5 get Course Info By Department");
            System.out.println("6 To view course info with sorting options");
            System.out.println("7 Delete Learner");
            System.out.println("0 Exit");

            System.out.println("Enter your choice:");

            int input = sc.nextInt();
            sc.nextLine();

            if (input == 0) {
                break;
            }

            switch (input) {

                case 1 -> {  // instructor signup by admin because admin has the access to onboard instructor
                    IO.println("Onboarding Instructor");
                authController.instructorSignup();
                }

                case 2 -> { //Displaying course info
                    adminDAO.getCourseInfo().forEach(System.out::println);
                }

                case 3 -> { // Displaying learner info
                    adminDAO.getLearnerInfo().forEach(System.out::println);
                }

                case 4 -> { //displaying instructor info
                    adminDAO.getInstructorInfo().forEach(System.out::println);
                }

                case 5 -> { //displays courses under each department
                    adminDAO.getCourseInfoByDepartment().forEach(System.out::println);
                }

                case 6 -> { //sorting courses
                    adminDAO.getCoursesInfoWithSorting().forEach(System.out::println);
                }

                case 7 -> { //deleting learner
                    System.out.println("Enter Learner ID to be Deleted:");
                    int learnerId = sc.nextInt();
                    adminDAO.deleteLearner(learnerId);
                }

                default -> System.out.println("Invalid Input, try again");
            }
        }
    }
}