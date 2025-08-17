package com.frontend;

import java.util.Scanner;

import com.controller.UserController;

public class ForgotPassword {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        UserController controller = new UserController();

	        System.out.println("====== Forgot Password ======");
	        System.out.print("Enter your registered Email: ");
	        String email = sc.nextLine();

	        System.out.print("Enter your new Password: ");
	        String newPassword = sc.nextLine();

	        String result = controller.forgotPassword(email, newPassword);
	        System.out.println(result);

	        sc.close();
	    }

}

