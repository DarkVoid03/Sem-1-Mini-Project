package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!"admin".equals(request.getSession().getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = Integer.parseInt(request.getParameter("userId"));

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps1 = con.prepareStatement(
                    "DELETE FROM book_requests WHERE user_id=?"
            );
            ps1.setInt(1, userId);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                    "DELETE FROM users WHERE id=? AND role='student'"
            );
            ps2.setInt(1, userId);
            ps2.executeUpdate();

            response.sendRedirect("viewStudents.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewStudents.jsp?error=true");
        }
    }
}
