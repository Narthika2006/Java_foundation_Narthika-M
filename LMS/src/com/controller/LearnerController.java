package com.controller;

import com.dao.LearnerDAO;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;

import java.sql.SQLException;
import java.util.*;

public class LearnerController {
    Scanner sc=new Scanner(System.in);
    LearnerDAO learnerDAO= new LearnerDaoImpl();
    public void process() {
        while(true){
        IO.println("-----------Learner DashBoard");
        IO.println("1. to see all enrolled courses");
        IO.println("2. to enroll in a course");
        IO.println("3.view Courses by Instructor 1");
        IO.println("4 view courses by Instructor 2");
        IO.println("5 Update Learner Details");

        IO.println("0.Exit");
        IO.println("-------------------------------");

        int input = sc.nextInt();
        switch(input){
            case 1 ->{
                Map<String,List<LearnerCourseDto>> map = learnerDAO.viewEnrolledCourses();
                for(String key : map.keySet()){
                    IO.println("Learner : "+key.toUpperCase());
                    List<LearnerCourseDto> list = map.get(key);
                    IO.println("courses enrolled by learner "+key);
                    list.forEach(System.out :: println);
                }
                break;

            }
            case 2 ->{

                IO.println("Enter the Learner Id :");
                int learnerId = sc.nextInt();

                IO.println("Enter the Course Id :");
                int courseId = sc.nextInt();

                IO.println("Amount paid :");
                double amount = sc.nextDouble();

                IO.println("Coupon code if applicable else give as nil :");
                String coupon = sc.next();

                if(coupon.equalsIgnoreCase("nil")) coupon = null;
                 learnerDAO.enrollcourses(learnerId,courseId,amount,coupon);
                 break;
            }
            case 3 -> {
                Map<String, List<CourseDto>> map = learnerDAO.viewCoursesByInstructorV1();
                for(String key :map.keySet()){
                    IO.println("Instructor: " + key.toUpperCase());
                    List<CourseDto> list = map.get(key);
                    IO.println("courses taught by instructor " + key);
                    list.forEach(System.out :: println);
                }
                break;

            }
            case 4 ->{

                    List<CourseInstructorStatDto> listDto = learnerDAO.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                    break;

            }

            case 5 ->{
                IO.println("Enter Username :");
                String name = sc.next();

                IO.println("Enter the learner name to be updated :");
                String u_name = sc.next();


                IO.println("Enter the course amount paid to be updated :");
                double u_amount = sc.nextDouble();
                int id = learnerDAO.getIdByName(name);
                try {
                    learnerDAO.updateLearner(id, u_name, u_amount);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;

            }

            default -> {
                System.out.println("Invalid Credentials");
            }}
        }
    }
}
