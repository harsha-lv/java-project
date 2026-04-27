package com.exam.io;
import java.io.*;

public class Serializer {
    public static void backupResult(Object obj, String name) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(name + ".dat"))) {
            oos.writeObject(obj);
            System.out.println("[IO] Object Serialized.");
        } catch (Exception e) { e.printStackTrace(); }
    }
}