package com.dao.impl;

import com.dao.SampleDao;
import com.dto.CourseDto;
import com.entity.Student;
import com.enums.SortDirection;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;

import java.util.List;
import java.util.stream.Collectors;

public class SampleDaoImpl implements SampleDao {
    @Override
    public int sum(int x, int y) {
        return 0;
    }

    /*
     * Validations:
     * mark of each subject shd be between 0-100
     * there shd be min 3 subject marks and max 7 subjects
     *
     * if percent > 75 : A
     * if percent > 65 : B
     * otherwise: C
     * */

    @Override
    public String computeGrade(List<Double> list) {

        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty.");
        }
        if(list.size() < 3 || list.size() > 7){
            throw new InvalidListException("Number of Subjects should be between 3 and 7");
        }

        list.forEach(e ->{
            if(e > 100 || e<0){
                throw new InvalidInputException("The marks should be between 1 and 100");
        }

        });
        // compute no. of subjects
        int numSubjects = list.size();
        // compute total marks
        double totalMarks = list.size() * 100;
        // compute marks scored
        double marksScored =  list.stream().mapToDouble(e -> e).sum();
        // compute percent
        double percent  = (marksScored * 100) / totalMarks;
        // compute grade
        return  percent >= 75? "A" : percent > 65? "B" : "C";

    }

    /*
    From Given list fetch all departments,
     */
    @Override
    public List<CourseDto> getCourseInfoByDepartment(List<List<CourseDto>> list) {
        return List.of();
    }

    @Override
    public List<String> getCityFromStudentList(List<Student> list) {
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        return list.stream().map(Student::getCity).distinct().toList();
    }

    @Override
    public long countStudentsByCity(List<Student> list, String city) {
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        if(city == null){
            throw new InvalidInputException("City cannot be null");
        }
        return list.stream().filter(s->s.getCity().equals(city)).count();
    }

    @Override
    public List<Student> sortStudentByAge(List<Student> list, SortDirection direction) {
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }
        if(direction==null){
            throw new InvalidInputException("Sorting Direction cannot be null ");

        }
        if(direction == SortDirection.ASC) {
            return list.stream().sorted((s1, s2) -> (int) (s1.getAge() - s2.getAge())).toList();
        }
        else{
            return list.stream().sorted((s1,s2) -> (int)(s2.getAge()-s1.getAge())).toList();
        }
    }


}
