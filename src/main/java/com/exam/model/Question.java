package com.exam.model;
import java.io.Serializable;

public class Question implements Serializable {
    public int id;
    public String text;
    public String[] options;
    public char correctOption;

    public Question(int id, String text, String a, String b, String c, String d, char correct) {
        this.id = id;
        this.text = text;
        this.options = new String[]{a, b, c, d};
        this.correctOption = correct;
    }
}