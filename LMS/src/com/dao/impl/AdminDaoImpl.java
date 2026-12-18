package com.dao.impl;

import com.dao.AdminDAO;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.repository.AdminRepository;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class AdminDaoImpl implements AdminDAO {
    AdminRepository adminRepository = new AdminRepository();
    Scanner sc = new Scanner(System.in);

    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();

    }

    @Override
    public List<LearnerDto> getLearnerInfo() {

        return adminRepository.getLearnerInfo();
    }

    @Override
    public List<InstructorDto> getInstructorInfo() {

        return adminRepository.getInstructorInfo();
    }
    //To display courses in each department
    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.getCourseInfo();

        List<String> listofdep = list.stream().map(c -> c.departmentName()).distinct().toList();//store the department names in seperate list

        int count = 1;
        for (String dep : listofdep) {
            IO.println("Press " + count++ + " for " + dep); //displaying options to the user
        }
        int input = sc.nextInt();//users chooses the particular department
        if (input < 1 || input > listofdep.size()) {
            IO.println("Invalid dept ..");
            return List.of();//it returns empty list
        }
        List<CourseDto> filterdList =
                list.stream().filter(dto -> dto.departmentName().equalsIgnoreCase(listofdep.get(input - 1)))
                        .toList(); //filtering the courseDto records using department names

        return filterdList;
    }

    @Override
    public List<CourseDto> getCoursesInfoWithSorting() {
        List<CourseDto> list = adminRepository.getCourseInfo();

        IO.println("1 for Sorting by fee ASC");
        IO.println("2 for Sorting by fee DESC");
        IO.println("3 for Sorting by natural order of  ID");
        IO.println("4 for Sorting by course name");
        int input = sc.nextInt();

        switch (input) {
            case 1 -> {
                IO.println("----------All Courses sorted by fee in Ascending order");
                return list.stream()
                        .sorted((CourseDto c1, CourseDto c2) -> (int) (c1.fee() - c2.fee())).toList();
            }

            case 2 -> {
                return list.stream()
                        //.sorted((CourseDto c1 , CourseDto c2) -> (int)(c2.fee() - c1.fee())).toList();
                        .sorted(Comparator.comparing(CourseDto::courseId)).toList();
            }

            case 3 -> {
                return list.stream()
                        .sorted((CourseDto c1, CourseDto c2) -> (int) (c1.courseId() - c2.courseId())).toList();//comparing the courseID to acheive natural ordering of courses
            }
            case 4 -> {
                return list.stream()
                        .sorted((CourseDto c1, CourseDto c2) -> c1.courseName().compareToIgnoreCase(c2.courseName())).toList(); //here it returns 1 or -1 or 0 based on the order
            }

            default -> {
                IO.println("invalid input..");
                return List.of();
            }
        }


    }

    @Override
    public void deleteLearner(int learnerId) throws SQLException {
        adminRepository.deleteLearner(learnerId);
    }
}
