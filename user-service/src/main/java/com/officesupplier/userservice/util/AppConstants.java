package com.officesupplier.userservice.util;

public final class AppConstants {

    private AppConstants() {
        // Prevent instantiation
    }

    // API Base Path
    public static final String API_BASE = "/api/users";

    // Success Messages
    public static final String USER_REGISTERED = "User registered successfully";
    public static final String USER_LOGIN_SUCCESS = "Login successful";
    public static final String USER_UPDATED = "User updated successfully";
    public static final String USER_DELETED = "User deleted successfully";
    public static final String USERS_FETCHED = "Users fetched successfully";
    public static final String USER_FETCHED = "User fetched successfully";

    // Error Messages
    public static final String USER_NOT_FOUND = "User not found";
    public static final String EMAIL_ALREADY_EXISTS = "Email already exists";
    public static final String PHONE_ALREADY_EXISTS = "Phone number already exists";
    public static final String INVALID_CREDENTIALS = "Invalid email or password";

}