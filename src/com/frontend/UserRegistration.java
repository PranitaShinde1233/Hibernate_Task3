package com.frontend;

import java.util.Scanner;

import com.controller.UserController;
import com.entity.User;

public class UserRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User();

        System.out.print("Enter your Name: ");
        user.setName(sc.nextLine());

        System.out.print("Enter your Email: ");
        user.setEmail(sc.nextLine());

        System.out.print("Enter your Password: ");
        user.setPassword(sc.nextLine());

        UserController controller = new UserController();
        String msg = controller.saveUser(user);
        System.out.println(msg);
        sc.close();
    }
}
