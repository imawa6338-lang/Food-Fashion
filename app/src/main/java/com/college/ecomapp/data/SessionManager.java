package com.college.ecomapp.data;

public class SessionManager {
    private static String name = "";
    private static String phone = "";

    private SessionManager() {
    }

    public static void setUser(String newName, String newPhone) {
        name = newName;
        phone = newPhone;
    }

    public static String getName() {
        return name;
    }

    public static String getPhone() {
        return phone;
    }

    public static boolean isLoggedIn() {
        return !name.trim().isEmpty();
    }
}

