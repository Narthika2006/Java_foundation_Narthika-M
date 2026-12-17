package com.dao.admin;

import com.dao.AdminDAO;
import com.dao.impl.AdminDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AdminDaoTestMocking {
    AdminDAO adminDAO = new AdminDaoImpl();
    @Test
    public void getCourseInfo(){
        Assertions.assertEquals(3, adminDAO.getCourseInfo().size());
    }
}
