package com.dao.admin;

import com.dao.AdminDAO;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.repository.AdminRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class AdminDoaWithMocking {




    @InjectMocks
    AdminDAO adminDAO = new AdminDaoImpl();

    @Mock
    AdminRepository adminRepository = new AdminRepository();
    //Scanner sc = new Scanner(System.in);

    @Test
    public void getCourseInfo(){
        CourseDto dto1 = new CourseDto(1,"course 1", 1000, "instructor 1", "department 1");
        CourseDto dto2 = new CourseDto(3,"course 2", 9000, "instructor 2", "department 2");
        CourseDto dto3 = new CourseDto(2,"course 3", 5000, "instructor 1", "department 1");

        List<CourseDto> test = Arrays.asList(dto1,dto2,dto3);

        when(adminRepository.getCourseInfo()).thenReturn(test);

        Assertions.assertEquals(3, adminDAO.getCourseInfo().size());

        verify(adminRepository,times(1)).getCourseInfo();
    }






}
