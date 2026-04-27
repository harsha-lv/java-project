package com.exam;
import com.exam.db.JDBCConnection;
import com.exam.model.Question;
import com.exam.threads.ExamSessionThread;
import com.exam.collections.SessionManager;
import java.sql.*;
import java.util.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Email: ");
        String email = sc.next();

        Connection c = JDBCConnection.getConnection();
        PreparedStatement ps = c.prepareStatement("SELECT student_id, name FROM students WHERE email=?");
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int sid = rs.getInt(1);
            String sname = rs.getString(2);
            if (!SessionManager.login(sid)) { System.out.println("User already in exam!"); return; }

            List<Question> qList = new ArrayList<>();
            ResultSet qrs = c.createStatement().executeQuery("SELECT * FROM questions");
            while(qrs.next()) qList.add(new Question(qrs.getInt(1), qrs.getString(3), qrs.getString(4), qrs.getString(5), qrs.getString(6), qrs.getString(7), qrs.getString(8).charAt(0)));

            ExecutorService exec = Executors.newFixedThreadPool(50);
            exec.execute(new ExamSessionThread(sid, sname, qList));
            exec.shutdown();
        } else { System.out.println("No User Found."); }
    }
}