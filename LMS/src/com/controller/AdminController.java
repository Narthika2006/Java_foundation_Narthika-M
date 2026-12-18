package com.controller;

import com.dao.AdminDAO;
import com.dao.InstructorDAO;
import com.dao.impl.AdminDaoImpl;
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

    public void process() throws SQLException {

        while (true) {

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

                case 1 -> {
                    // Instructor onboarding logic will be handled here
                }

                case 2 -> adminDAO.getCourseInfo().forEach(System.out::println);

                case 3 -> adminDAO.getLearnerInfo().forEach(System.out::println);

                case 4 -> adminDAO.getInstructorInfo().forEach(System.out::println);

                case 5 -> adminDAO.getCourseInfoByDepartment().forEach(System.out::println);

                case 6 -> adminDAO.getCoursesInfoWithSorting().forEach(System.out::println);

                case 7 -> {
                    System.out.println("Enter Learner ID to be Deleted:");
                    int learnerId = sc.nextInt();
                    adminDAO.deleteLearner(learnerId);
                }

                default -> System.out.println("Invalid Input, try again");
            }
        }
    }
}