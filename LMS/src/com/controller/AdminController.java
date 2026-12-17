package com.controller;

import com.dao.AdminDAO;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;
import java.util.Scanner;

public class AdminController {
    Scanner sc=new Scanner(System.in);
    AdminDAO adminDAO=new AdminDaoImpl();
    public void process(){
        IO.println("----------ADMIN----------");
        IO.println("1 to onboard instructor"); //-- u guys do it
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 get Course Info By Department");
        IO.println("6 To view course info with sorting options");
        IO.println("7 Delete Learner");
        IO.println("0 Exit");

    }



    public List<CourseDto> getCoursesInfo() {

        return adminDAO.getCourseInfo();
    }

    public List<LearnerDto> getLearnerInfo(){
        return adminDAO.getLearnerInfo();
    }

    public List<InstructorDto> getInstructorInfo(){
        return adminDAO.getInstructorInfo();
    }


    public List<CourseDto> getCoursesInfoByDepartment() {
        return adminDAO.getCourseInfoByDepartment();
    }

    public List<CourseDto> getCoursesInfoWithSorting() {

        return adminDAO.getCoursesInfoWithSorting();
    }


    public void deleteLearner(int learnerId) {
        adminDAO.deleteLearner(learnerId);
    }
}
