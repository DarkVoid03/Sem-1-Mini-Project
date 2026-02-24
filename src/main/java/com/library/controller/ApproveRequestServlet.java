package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.util.Calendar;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ApproveRequestServlet")
public class ApproveRequestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try (Connection con = DBConnection.getConnection()) {

            int requestId = Integer.parseInt(request.getParameter("requestId"));
            int userId = Integer.parseInt(request.getParameter("userId"));
            int bookId = Integer.parseInt(request.getParameter("bookId"));

            int borrowDays = 14;
            try (PreparedStatement psBook = con.prepareStatement(
                    "SELECT borrow_days FROM books WHERE id=?")) {
                psBook.setInt(1, bookId);
                try (ResultSet rsBook = psBook.executeQuery()) {
                    if (rsBook.next()) {
                        borrowDays = rsBook.getInt("borrow_days");
                    }
                }
            }

            try (PreparedStatement psApprove = con.prepareStatement(
                    "UPDATE book_requests SET status='APPROVED' WHERE id=?")) {
                psApprove.setInt(1, requestId);
                psApprove.executeUpdate();
            }

            Calendar cal = Calendar.getInstance();
            Date issueDate = new Date();
            cal.setTime(issueDate);
            cal.add(Calendar.DAY_OF_MONTH, borrowDays);
            Date dueDate = cal.getTime();

            try (PreparedStatement psIssue = con.prepareStatement(
                    "INSERT INTO issue_records (user_id, book_id, issue_date, due_date) VALUES (?,?,?,?)")) {
                psIssue.setInt(1, userId);
                psIssue.setInt(2, bookId);
                psIssue.setDate(3, new java.sql.Date(issueDate.getTime()));
                psIssue.setDate(4, new java.sql.Date(dueDate.getTime()));
                psIssue.executeUpdate();
            }

            try (PreparedStatement psUpdate = con.prepareStatement(
                    "UPDATE books SET available = available - 1 WHERE id=? AND available > 0")) {
                psUpdate.setInt(1, bookId);
                psUpdate.executeUpdate();
            }

            response.sendRedirect("adminDashboard.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
