package com.exam.threads;

import com.exam.model.Question;
import com.exam.dao.ResultDAO;
import com.exam.io.*;
import com.exam.collections.SessionManager;
import java.util.*;

public class ExamSessionThread implements Runnable {
    private int id;
    private String name;
    private List<Question> qs;
    private int score = 0;
    private final Object lock = new Object();

    public ExamSessionThread(int id, String name, List<Question> qs) {
        this.id = id;
        this.name = name;
        this.qs = qs;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        TimerThread timer = new TimerThread(120, lock);
        timer.start();

        try {
            for (int i = 0; i < qs.size(); i++) {
                Question q = qs.get(i);
                String ans = "";
                boolean validEntry = false;

                // --- IMPROPER I/O HANDLING START ---
                while (!validEntry) {
                    System.out.println("\nQ" + (i + 1) + ": " + q.text);
                    System.out.println("A) " + q.options[0] + " B) " + q.options[1] + " C) " + q.options[2] + " D) " + q.options[3]);
                    System.out.print("Your Answer (A/B/C/D): ");

                    ans = sc.next().toUpperCase();

                    // Check if input is exactly one character and is A, B, C, or D
                    if (ans.length() == 1 && ans.matches("[A-D]")) {
                        validEntry = true;
                    } else {
                        System.out.println(">> [INVALID INPUT] '" + ans + "' is not a valid option. Please enter A, B, C, or D.");
                    }
                }
                // --- IMPROPER I/O HANDLING END ---

                if (ans.charAt(0) == q.correctOption) {
                    score++;
                }
            }
        } catch (Exception e) {
            System.err.println("An error occurred during the session: " + e.getMessage());
        } finally {
            timer.running = false; // Stop the timer background thread

            System.out.println("\n========================================");
            System.out.println("   EXAM FINISHED FOR: " + name);
            System.out.println("   FINAL SCORE: " + score + " / " + qs.size());
            System.out.println("========================================");

            // Persist and backup data as per PDF Requirements
            new ResultDAO().save(id, score);
            ReportGenerator.generateTextReport(name, score);
            Serializer.backupResult(score, name);

            // Clean up session in memory (Collections requirement)
            SessionManager.logout(id);
        }
    }
}