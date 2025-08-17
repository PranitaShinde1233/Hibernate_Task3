package com.service;

import java.time.LocalDateTime;
import java.util.regex.Pattern;
import org.mindrot.jbcrypt.BCrypt;
import com.dao.UserDao;
import com.entity.User;
import com.frontend.EmailUtil;

public class UserService {

    public String saveUser(User user) {
        String validation = validateUser(user);
        if (!"VALID".equals(validation)) {
            return validation;
        }

        UserDao dao = new UserDao();
        if (dao.isEmailExit(user.getEmail())) {
            return "❌ Email already in use.";
        }

        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hashedPassword);
        user.setDateOfcreation(LocalDateTime.now());
        user.setDateOfModification(LocalDateTime.now());

        boolean success = dao.saveUser(user);

        if (success) {
            EmailUtil.sendEmail(user.getEmail(), "🎉 Registration Successful", "Welcome " + user.getName() + "!\n\nYour registration was successful.");
            return "✅ Registration successful!";
        }
        return "❌ Registration failed.";
    }

    public String loginUser(String email, String password) {
        UserDao dao = new UserDao();
        User user = dao.getUserByEmail(email);

        if (user == null) {
            return "❌ Email not found.";
        }

        if (BCrypt.checkpw(password, user.getPassword())) {
            EmailUtil.sendEmail(user.getEmail(), "🔐 Login Alert", "Hello " + user.getName() + ",\n\nYou have successfully logged in at " + LocalDateTime.now());
            return "✅ Login successful!";
        }
        return "❌ Incorrect password.";
    }

    public String forgotPassword(String email, String newPassword) {
        UserDao dao = new UserDao();
        User user = dao.getUserByEmail(email);

        if (user == null) {
            return "❌ Email not found.";
        }

        String hashed = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        boolean updated = dao.updatePasswordByEmail(email, hashed);

        if (updated) {
            EmailUtil.sendEmail(email, "🔄 Password Reset", "Hello " + user.getName() + ",\n\nYour password has been successfully reset.");
            return "✅ Password updated successfully.";
        }
        return "❌ Password update failed.";
    }

    private String validateUser(User user) {
        if (user.getName() == null || user.getName().trim().isEmpty())
            return "❌ Name is required.";
        if (user.getEmail() == null || user.getEmail().trim().isEmpty())
            return "❌ Email is required.";
        if (!Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", user.getEmail()))
            return "❌ Invalid email format.";
        if (user.getPassword() == null || user.getPassword().trim().isEmpty())
            return "❌ Password is required.";
        if (!Pattern.matches("^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=]).{8,}$", user.getPassword()))
            return "❌ Weak password. Use 8+ chars, upper-case, digit, special char.";
        return "VALID";
    }
}
