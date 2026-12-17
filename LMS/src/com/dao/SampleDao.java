package com.dao;

import com.dto.CourseDto;
import com.entity.Student;
import com.enums.SortDirection;

import java.util.List;

public interface SampleDao {
    int sum(int x,int y);

    String computeGrade(List<Double> list);
    public List<CourseDto> getCourseInfoByDepartment(List<List<CourseDto>> list);
    List<String> getCityFromStudentList(List<Student> list);
    long countStudentsByCity(List<Student> list,String city);
   List<Student> sortStudentByAge(List<Student> list, SortDirection direction);
}
