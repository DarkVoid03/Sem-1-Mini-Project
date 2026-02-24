package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DenyRequestServlet")
public class DenyRequestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int requestId = Integer.parseInt(request.getParameter("requestId"));

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE book_requests SET status='DENIED' WHERE id=?")) {

            ps.setInt(1, requestId);
            ps.executeUpdate();

            response.sendRedirect("viewRequests.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewRequests.jsp?error=true");
        }
    }
}
