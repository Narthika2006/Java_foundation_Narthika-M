package com.controller;

import com.dao.LearnerDAO;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.LearnerCourseDto;

import java.util.*;

public class LearnerController {
    Scanner sc=new Scanner(System.in);
    LearnerDAO learnerDAO= new LearnerDaoImpl();
    public void process() {
        IO.println("-----------Learner DashBoard");
        IO.println("1. to see all enrolled courses");
        IO.println("2. to enroll in a course");
        IO.println("3.view Courses by Instructor");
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

            }
            case 2 ->{

            }
            case 3 -> {
                Map<String, List<CourseDto>> map = learnerDAO.viewCoursesByInstructorV1();
                for(String key :map.keySet()){
                    IO.println("Instructor: " + key.toUpperCase());
                    List<CourseDto> list = map.get(key);
                    IO.println("--courses taught by instructor " + key);
                    list.forEach(System.out :: println);
                }
            }
            default -> {
                System.out.println("Invalid Credentials");



            }
        }
    }
}
