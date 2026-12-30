package com.example.studenthelper;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthManager {
    private static final String PREF_NAME = "student_helper_auth";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_PASSWORD = "user_password";
    private static final String KEY_IS_INITIALIZED = "is_initialized";

    private final SharedPreferences prefs;

    public AuthManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        initializeDefaultUser();
    }

    private void initializeDefaultUser() {
        if (!prefs.getBoolean(KEY_IS_INITIALIZED, false)) {
            prefs.edit()
                    .putString(KEY_USER_NAME, "Test Student")
                    .putString(KEY_USER_EMAIL, "student@test.com")
                    .putString(KEY_USER_PASSWORD, "123456")
                    .putBoolean(KEY_IS_INITIALIZED, true)
                    .apply();
        }
    }

    public boolean registerUser(String name, String email, String password) {
        prefs.edit()
                .putString(KEY_USER_NAME, name)
                .putString(KEY_USER_EMAIL, email)
                .putString(KEY_USER_PASSWORD, password)
                .apply();
        return true;
    }

    public boolean userExists(String email) {
        String savedEmail = prefs.getString(KEY_USER_EMAIL, "student@test.com");
        return savedEmail.equalsIgnoreCase(email.trim());
    }

    public boolean updatePassword(String email, String newPassword) {
        if (userExists(email)) {
            prefs.edit()
                    .putString(KEY_USER_PASSWORD, newPassword)
                    .apply();
            return true;
        }
        return false;
    }

    public boolean validateLogin(String email, String password) {
        String savedEmail = prefs.getString(KEY_USER_EMAIL, "student@test.com");
        String savedPassword = prefs.getString(KEY_USER_PASSWORD, "123456");
        return savedEmail.equalsIgnoreCase(email) && savedPassword.equals(password);
    }

    public String getUserName() {
        return prefs.getString(KEY_USER_NAME, "Test Student");
    }

    public String getUserEmail() {
        return prefs.getString(KEY_USER_EMAIL, "student@test.com");
    }
}
