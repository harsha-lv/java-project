package com.exam.io;
import java.io.*;

public class ReportGenerator {
    public static void generateTextReport(String name, int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(name + "_result.txt"))) {
            writer.write("Exam Result for: " + name + "\nScore: " + score + "/5");
            System.out.println("[IO] Report generated for " + name);
        } catch (IOException e) { e.printStackTrace(); }
    }
}