package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewMyBooksServlet")
public class ViewMyBooksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<MyBook> myBooks = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT b.title, ir.issue_date, ir.due_date " +
                     "FROM issue_records ir " +
                     "JOIN books b ON ir.book_id=b.id " +
                     "WHERE ir.user_id=?"
             )) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                MyBook mb = new MyBook();
                mb.title = rs.getString("title");
                mb.issueDate = rs.getDate("issue_date");
                mb.dueDate = rs.getDate("due_date");
                myBooks.add(mb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("myBooks", myBooks);
        request.getRequestDispatcher("myBooks.jsp").forward(request, response);
    }

    public static class MyBook {
        public String title;
        public java.sql.Date issueDate;
        public java.sql.Date dueDate;
    }
}
