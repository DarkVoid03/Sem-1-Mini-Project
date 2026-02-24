package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ReturnBookServlet")
public class ReturnBookServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }

        int issueId = Integer.parseInt(request.getParameter("issueId"));
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps1 = con.prepareStatement(
                    "DELETE FROM issue_records WHERE id=?");
            ps1.setInt(1, issueId);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE books SET available = available + 1 WHERE id=?");
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            response.sendRedirect("viewIssuedBooks.jsp?msg=returned");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewIssuedBooks.jsp?error=returnFailed");
        }
    }
}
