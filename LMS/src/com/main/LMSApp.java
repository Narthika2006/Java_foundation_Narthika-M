package com.main;

import com.controller.AuthController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.repository.AuthRepository;

import java.util.Scanner;

public class LMSApp {
    void main(){
        Scanner sc=new Scanner(System.in);
        AuthController authController=new AuthController();
        while(true) {
            IO.println(("---------LOGIN---------"));
            IO.println("1. Login ");
            IO.println("2. Signup");
            IO.println("0. Exit");
            IO.println("--------------------------");
            int input = sc.nextInt();
            if(input== 0){
                break;
            }

            switch(input){
                case 1 -> {

                      authController.login();

                }
                case 2 -> {
                    authController.signUp();



                }
                case 0 -> {
                    System.out.println("Application exiting");
                }
            }
        }

    }
}
