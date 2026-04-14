package com.example;

public class UserService {
    public boolean isValidPassword(String password) {
        if (password == null) return false;
        
        // Rule: Password must be at least 8 characters long and contain '@'
        boolean hasMinimumLength = password.length() >= 8;
        boolean hasSpecialChar = password.contains("@");
        
        return hasMinimumLength && hasSpecialChar;
    }
}