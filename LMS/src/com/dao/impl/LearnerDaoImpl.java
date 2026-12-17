package com.dao.impl;

import com.dao.LearnerDAO;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerCourseDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDAO {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();
        return listCourses
                .stream()
                .collect(Collectors.groupingBy(CourseDto::InstructorName));

    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() {


        return learnerRepository.viewCoursesByInstructorV2();
    }

    @Override
    public Map<String, List<LearnerCourseDto>> viewEnrolledCourses() {
        try {
            List<LearnerCourseDto> listEnrolledCourses = learnerRepository.getEnrolledCourses();
            return listEnrolledCourses.stream().collect(Collectors.groupingBy(LearnerCourseDto::learnerName));
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }

    }

    @Override
    public int getIdByName(String name) {
        return learnerRepository.getIdByName(name);
    }


    @Override
    public void enrollcourses(int learnerId, int courseId, double amount, String coupon) {

        learnerRepository.enrollcourses(learnerId, courseId, amount, coupon);
    }

    @Override
    public void updateLearner(int id, String u_name, double u_amount) throws SQLException {
        learnerRepository.updateLearner(id, u_name, u_amount);
    }

}
