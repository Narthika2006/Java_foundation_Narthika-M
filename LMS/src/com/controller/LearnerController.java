
package com.controller;

import com.dao.LearnerDAO;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;
import com.exception.InvalidCourseIdException;
import com.exception.InvalidEnrollmentException;
import com.exception.InvalidLearnerIdException;

import java.sql.SQLException;
import java.util.*;

public class LearnerController {

    Scanner sc = new Scanner(System.in);
    LearnerDAO learnerDAO = new LearnerDaoImpl();

    public void process() {

        while (true) {
            IO.println("-----------Learner DashBoard-----------");
            IO.println("1. to see all enrolled courses");
            IO.println("2. to enroll in a course");
            IO.println("3. view Courses by Instructor 1");
            IO.println("4. view courses by Instructor 2");
            IO.println("5. Update Learner Details");
            IO.println("0. Exit");
            IO.println("-------------------------------");

            int input = sc.nextInt();

            try {
                switch (input) {

                    case 1 -> { //to see all the enrolled courses by that user
                        IO.println("Enter Learner Id:");
                        int learnerId = sc.nextInt();

                        if (!learnerDAO.isLearnerExists(learnerId)) {
                            throw new InvalidLearnerIdException("Learner not Exists");

                        }

                        Map<String, List<LearnerCourseDto>> map =
                                learnerDAO.viewEnrolledCourses(learnerId);

                        if (map.isEmpty()) {
                            IO.println("No enrolled courses found");
                        }

                        for (String key : map.keySet()) {
                            IO.println("Learner : " + key.toUpperCase());
                            IO.println("Courses enrolled by learner " + key);
                            map.get(key).forEach(System.out::println);
                        }
                    }

                    case 2 -> {
                        IO.println("Enter the Learner Id :");
                        int learnerId = sc.nextInt();

                        IO.println("Enter the Course Id :");
                        int courseId = sc.nextInt();

                        IO.println("Amount paid :");
                        double amount = sc.nextDouble();

                        IO.println("Coupon code if applicable else give as nil :");
                        String coupon = sc.next();

                        if (coupon.equalsIgnoreCase("nil")) {
                            coupon = null;
                        }
                        if (!learnerDAO.isLearnerExists(learnerId)) {
                            throw new InvalidLearnerIdException("Learner not Exists");

                        }
                        if(!learnerDAO.isCourseExists(courseId)){
                            throw new InvalidCourseIdException("Course Not Exists");
                        }
                       if(learnerDAO.isAlreadyEnrolled(learnerId,courseId)){
                           throw new InvalidEnrollmentException("Learner Already enrolled in this course");
                       }
                        learnerDAO.enrollcourses(learnerId, courseId, amount, coupon);
                    }

                    case 3 -> {
                        Map<String, List<CourseDto>> map =
                                learnerDAO.viewCoursesByInstructorV1();

                        for (String key : map.keySet()) {
                            IO.println("Instructor: " + key.toUpperCase());
                            IO.println("Courses taught by instructor " + key);
                            map.get(key).forEach(System.out::println);
                        }
                    }

                    case 4 -> {
                        List<CourseInstructorStatDto> listDto =
                                learnerDAO.viewCoursesByInstructorV2();

                        listDto.forEach(System.out::println);
                    }

                    case 5 -> {
                        IO.println("Enter the Learner Id:");
                        int learnerId = sc.nextInt();

                        if (!learnerDAO.isLearnerExists(learnerId)) {
                            throw new InvalidLearnerIdException("Learner not exists");

                        }

                        IO.println("Enter the learner name to be updated:");
                        String u_name = sc.next();

                        learnerDAO.updateLearner(learnerId, u_name);
                    }

                    case 0 -> {
                        return;
                    }

                    default -> {
                        IO.println("Invalid Choice");
                    }
                }

            } catch (SQLException e) {
                IO.println("Error : " + e.getMessage());
            }
            catch (InvalidEnrollmentException e){
                IO.println(e.getMessage());
            }catch (InvalidLearnerIdException e){
                IO.println(e.getMessage());
            }catch (InvalidCourseIdException e){
                IO.println(e.getMessage());
            }
        }
    }
}
