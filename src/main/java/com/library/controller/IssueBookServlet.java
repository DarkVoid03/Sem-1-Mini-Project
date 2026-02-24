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
import jakarta.servlet.http.HttpSession;

@WebServlet("/IssueBookServlet")
public class IssueBookServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookId = Integer.parseInt(request.getParameter("bookId"));
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        try (Connection con = DBConnection.getConnection()) {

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

            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            cal.add(Calendar.DAY_OF_MONTH, borrowDays);
            java.sql.Date dueDate = new java.sql.Date(cal.getTimeInMillis());

            try (PreparedStatement ps1 = con.prepareStatement(
                    "INSERT INTO issue_records (user_id, book_id, issue_date, due_date) VALUES (?,?,?,?)")) {
                ps1.setInt(1, userId);
                ps1.setInt(2, bookId);
                ps1.setDate(3, new java.sql.Date(new Date().getTime()));
                ps1.setDate(4, dueDate);
                ps1.executeUpdate();
            }

            try (PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE books SET available = available - 1 WHERE id=? AND available > 0")) {
                ps2.setInt(1, bookId);
                ps2.executeUpdate();
            }

            response.sendRedirect("ViewBooksServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
