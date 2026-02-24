package com.library.controller;

import com.library.dao.DBConnection;
import com.library.dao.EmailUtil;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

@WebListener
public class DeadlineReminder implements ServletContextListener {

    private Timer timer;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        timer = new Timer(true);

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                sendDeadlineReminders();
            }
        }, 0, 24 * 60 * 60 * 1000);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (timer != null) {
            timer.cancel();
        }
    }

    private void sendDeadlineReminders() {

        String sql =
            "SELECT u.email, b.title, ir.due_date " +
            "FROM issue_records ir " +
            "JOIN users u ON ir.user_id = u.id " +
            "JOIN books b ON ir.book_id = b.id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Calendar calToday = Calendar.getInstance();
            calToday.set(Calendar.HOUR_OF_DAY, 0);
            calToday.set(Calendar.MINUTE, 0);
            calToday.set(Calendar.SECOND, 0);
            calToday.set(Calendar.MILLISECOND, 0);
            java.util.Date today = calToday.getTime();

            while (rs.next()) {

                String email = rs.getString("email");
                String bookTitle = rs.getString("title");
                Date dueDateSql = rs.getDate("due_date");

                Calendar calDue = Calendar.getInstance();
                calDue.setTime(dueDateSql);
                calDue.set(Calendar.HOUR_OF_DAY, 0);
                calDue.set(Calendar.MINUTE, 0);
                calDue.set(Calendar.SECOND, 0);
                calDue.set(Calendar.MILLISECOND, 0);
                java.util.Date dueDate = calDue.getTime();

                long diffMillis = dueDate.getTime() - today.getTime();
                long daysLeft = diffMillis / (1000 * 60 * 60 * 24);

                if (daysLeft == 1) {
                    String subject = "Library Reminder: Book Due Soon";
                    String message =
                        "Dear User,\n\n" +
                        "This is a reminder that the book \"" + bookTitle + "\" " +
                        "is due for return in 2 days (" + dueDate + ").\n\n" +
                        "Please return the book on time to avoid penalties.\n\n" +
                        "Library Management System";

                    EmailUtil.sendEmail(email, subject, message);
                    System.out.println("Reminder sent to: " + email + " for book: " + bookTitle);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
