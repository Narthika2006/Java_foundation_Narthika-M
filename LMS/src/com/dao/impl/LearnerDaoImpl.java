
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
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() throws SQLException {
        return learnerRepository.viewCoursesByInstructorV2();
    }

    @Override
    public Map<String, List<LearnerCourseDto>> viewEnrolledCourses(int learnerId) throws SQLException {
        List<LearnerCourseDto> listEnrolledCourses =
                learnerRepository.getEnrolledCourses(learnerId);

        return listEnrolledCourses
                .stream()
                .collect(Collectors.groupingBy(LearnerCourseDto::learnerName));
    }

    @Override
    public int getLearnerIdByUserId(int userId) throws SQLException {
        return learnerRepository.getLearnerIdByUserId(userId);
    }

    @Override
    public int getIdByName(String name) throws SQLException {
        return learnerRepository.getIdByName(name);
    }

    @Override
    public void enrollcourses(int learnerId, int courseId, double amount, String coupon)
            throws SQLException {

        learnerRepository.enrollcourses(learnerId, courseId, amount, coupon);
    }

    @Override
    public void updateLearner(int id, String u_name) throws SQLException {
        learnerRepository.updateLearner(id, u_name);
    }

    @Override
    public boolean isLearnerExists(int learnerId) throws SQLException {
        return learnerRepository.isLearnerExists(learnerId);
    }

    @Override
    public boolean isCourseExists(int courseId) throws SQLException {
        return learnerRepository.isCourseExists(courseId);
    }

    @Override
    public boolean isAlreadyEnrolled(int learnerId, int courseId) throws SQLException {
        return learnerRepository.isAlreadyEnrolled(learnerId, courseId);
    }
}
