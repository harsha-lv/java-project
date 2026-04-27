package com.exam.collections;
import java.util.*;

public class SessionManager {
    private static final Set<Integer> activeUsers = Collections.synchronizedSet(new HashSet<>());

    public static boolean login(int studentId) {
        if (activeUsers.contains(studentId)) return false;
        activeUsers.add(studentId);
        return true;
    }

    public static void logout(int studentId) {
        activeUsers.remove(studentId);
    }
}