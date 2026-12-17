
package com.controller;

import java.util.Scanner;

public class InstructorController {

    Scanner sc = new Scanner(System.in);

    public void process() {

        while (true) {
            IO.println("--------Instructor DashBoard---------");
            IO.println("1 Show Instructor Courses");
            IO.println("2 Edit Instructor Profile");
            IO.println("3 Logout");
            IO.println("Enter Option :");

            int option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    IO.println("Show Instructor Courses");
                }

                case 2 -> {
                    IO.println("1 Edit Instructor Email");
                    IO.println("2 Edit Instructor Contact");
                    IO.println("Enter option :");

                    int op = sc.nextInt();

                    switch (op) {
                        case 1 -> IO.println("Editing Email");
                        case 2 -> IO.println("Editing Contact");
                        default -> IO.println("Invalid Input");
                    }
                }

                case 3 -> {
                    return;
                }

                default -> IO.println("Invalid Input");
            }
        }
    }
}
