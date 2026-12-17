package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.entity.Contact;
import com.entity.Instructor;
import com.entity.Learner;
import com.entity.User;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.dto.InstructorDetailsDto;

import java.util.List;
import java.util.Scanner;

public class AuthController {
    AuthDao authDao = new AuthDaoImpl();
    Scanner sc = new Scanner(System.in);
    AdminController adminController = new AdminController();
    LearnerController learnerController = new LearnerController();

    public void signUp(){
        IO.println("----------SignUp----------");

        IO.println("Enter the Name :");
        String name = sc.next();
        IO.println("Enter the User name :");
        String username = sc.next();

        IO.println("Enter password : ");
        String password = sc.next();
        IO.println("Enter Primary Contact : ");
        String contact = sc.next();
        IO.println("Enter Primary Email : ");
        String email = sc.next();
        //Skipping address as null
        /*IO.println("Enter the role : ");
        String role = sc.next();
        IO.println("Is Active : yes/no ?");
        String isActive = sc.next();
        boolean res = false;
        if(isActive.equalsIgnoreCase("yes")) res = true;
        */
        User user = new User(username,password,Role.LEARNER,true);
        Contact cont = new Contact();
        cont.setPrimaryContact(contact);
        cont.setPrimaryEmail(email);

        Learner learner = new Learner();
        learner.setName(name);
        learner.setContact(cont);
        learner.setUser(user);
       authDao.signup(learner);
       IO.println("Signup Successfull ,Go to login");


    }


    public void login() {

        IO.println("Username :");
        String username = sc.next();

        IO.println("Password :");
        String password = sc.next();

        try {

            Role role = authDao.login(username, password);

            System.out.println("Welcome " + role);

            switch (role) {

                case LEARNER -> {
                    // Learner dashboard
                    learnerController.process();

                }

                case INSTRUCTOR -> {
                    // Instructor dashboard
                }

                case ADMIN -> {

                    while (true) {

                        adminController.process();

                        System.out.println("Enter your choice:");

                        int input = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        if (input == 0) {
                            break;
                        }

                        switch (input) {

                            case 1 -> {
                                InstructorDetailsDto ins = instructorSignup();
                                IO.println("name :"+ins.instructor_name());
                                IO.println("username :"+ins.username());
                                IO.println("password :"+ins.password());
                                IO.println("Department :"+ins.department());

                            }

                            case 2 -> {
                                List<CourseDto> list =
                                        adminController.getCoursesInfo();

                                list.forEach(System.out::println);
                            }
                            case 3 -> {
                                List<LearnerDto> list = adminController.getLearnerInfo();
                                list.forEach(System.out :: println);
                            }
                            case 4 -> {
                                List<InstructorDto> list = adminController.getInstructorInfo();
                                list.forEach(System.out :: println);
                            }
                            case 5 -> {
                                List<CourseDto> list = adminController.getCoursesInfoByDepartment();
                                list.forEach(System.out :: println);
                            }
                            case 6 ->{
                                List<CourseDto> list = adminController.getCoursesInfoWithSorting();
                                list.forEach(System.out :: println);
                            }
                            case 7 ->{
                                IO.println("Enter Learner ID to be Deleted :");
                                int learnerId = sc.nextInt();
                                adminController.deleteLearner(learnerId);
                            }
                            default -> {
                                IO.println("Invalid Input, try again");
                            }
                        }
                    }
                }
            }

        } catch (InvalidCredentialsException e) {

            IO.println("Invalid Credentials");
        }
    }

    public InstructorDetailsDto instructorSignup(){
        IO.println("Enter the Name :");
        String name = sc.next();
        IO.println("Enter the User name :");
        String username = sc.nextLine();
        sc.nextLine();
        IO.println("Enter password : ");
        String password = sc.next();

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(Role.INSTRUCTOR);
        user.setActive(true);
        IO.println("Enter Primary Contact : ");
        String contact = sc.next();
        IO.println("Enter Primary Email : ");
        String email = sc.next();
        Contact cont = new Contact();
        cont.setPrimaryEmail(email);
        cont.setPrimaryContact(contact);
        Instructor instructor = new Instructor();
        instructor.setName(name);
         instructor.setUser(user);
         instructor.setContact(cont);
         instructor.setSalary(30000);

        return authDao.instructorSignUp(instructor);

    }
    }


