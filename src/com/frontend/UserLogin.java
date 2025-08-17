package com.frontend;

import java.util.Scanner;

import com.controller.UserController;

public class UserLogin {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserController controller = new UserController();

        System.out.println("======= User Login =======");
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String result = controller.loginUser(email, password);
        System.out.println(result);
        sc.close();
}
}
