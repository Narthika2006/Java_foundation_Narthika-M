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

import java.util.List;
import java.util.Scanner;

public class AdminController {
    Scanner sc=new Scanner(System.in);
    AdminDAO adminDAO=new AdminDaoImpl();
   InstructorController instructorController=new InstructorController();
    public void process(){

        while (true) {

            IO.println("----------ADMIN----------");
            IO.println("1 to onboard instructor"); //-- u guys do it
            IO.println("2 to view course info");
            IO.println("3 to view learner info");
            IO.println("4 to view instructor info");
            IO.println("5 get Course Info By Department");
            IO.println("6 To view course info with sorting options");
            IO.println("7 Delete Learner");
            IO.println("0 Exit");

            System.out.println("Enter your choice:");

            int input = sc.nextInt();
            sc.nextLine(); // Consume newline

            if (input == 0) {
                break;
            }

            switch (input) {

                case 1 -> {
                    InstructorDetailsDto ins = instructorController.instructorSignup();
                    IO.println("name :"+ins.instructor_name());
                    IO.println("username :"+ins.username());
                    IO.println("password :"+ins.password());
                    IO.println("Department :"+ins.department());

                }

                case 2 -> {
                    List<CourseDto> list =
                            adminDAO.getCourseInfo();

                    list.forEach(System.out::println);
                }
                case 3 -> {
                    List<LearnerDto> list = adminDAO.getLearnerInfo();
                    list.forEach(System.out :: println);
                }
                case 4 -> {
                    List<InstructorDto> list = adminDAO.getInstructorInfo();
                    list.forEach(System.out :: println);
                }
                case 5 -> {
                    List<CourseDto> list = adminDAO.getCourseInfoByDepartment();
                    list.forEach(System.out :: println);
                }
                case 6 ->{
                    List<CourseDto> list = adminDAO.getCoursesInfoWithSorting();
                    list.forEach(System.out :: println);
                }
                case 7 ->{
                    IO.println("Enter Learner ID to be Deleted :");
                    int learnerId = sc.nextInt();
                    adminDAO.deleteLearner(learnerId);
                }
                default -> {
                    IO.println("Invalid Input, try again");
                }
            }
        }
    }
}






