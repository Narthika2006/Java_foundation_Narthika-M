
package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.InstructorDetailsDto;
import com.entity.Contact;
import com.entity.Instructor;
import com.entity.Learner;
import com.entity.User;
import com.enums.Role;
import com.exception.InvalidCredentialsException;

import java.sql.SQLException;
import java.util.Scanner;

public class AuthController {

    AuthDao authDao = new AuthDaoImpl();
    Scanner sc = new Scanner(System.in);

    AdminController adminController = new AdminController();
    LearnerController learnerController = new LearnerController();
    InstructorController instructorController = new InstructorController();

    public void signUp() {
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

        User user = new User(username, password, Role.LEARNER, true);

        Contact cont = new Contact();
        cont.setPrimaryContact(contact);
        cont.setPrimaryEmail(email);

        Learner learner = new Learner();
        learner.setName(name);
        learner.setContact(cont);
        learner.setUser(user);

        authDao.signup(learner);
        IO.println("Signup Successful, Go to login");
    }

    public InstructorDetailsDto instructorSignup() {

        IO.println("Enter the Name :");
        String name = sc.next();

        IO.println("Enter the User name :");
        String username = sc.next();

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

    public void login() {

        IO.println("Username :");
        String username = sc.next();

        IO.println("Password :");
        String password = sc.next();

        try {
            Role role = authDao.login(username, password); //login returns enum Role from that we can identify the different users

            System.out.println("Welcome " + role);

            switch (role) {
                case LEARNER -> learnerController.process();//shows the learner dashboard

                case INSTRUCTOR -> instructorController.process();//shows the instructor dashboard

                case ADMIN -> adminController.process(); // shows admin dashboard
            }

        } catch (InvalidCredentialsException e) {
            IO.println("Invalid Credentials");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
