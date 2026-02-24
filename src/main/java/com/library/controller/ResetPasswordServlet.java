package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String otp = request.getParameter("otp");
        String newPass = request.getParameter("password");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE users SET password=?, otp=NULL WHERE email=? AND otp=?")) {

            ps.setString(1, newPass);
            ps.setString(2, email);
            ps.setString(3, otp);

            int updated = ps.executeUpdate();

            if (updated > 0) {
                response.sendRedirect("login.jsp?msg=passwordResetSuccess");
            } else {
                response.sendRedirect("resetPassword.jsp?error=invalidOtp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("resetPassword.jsp?error=server");
        }
    }
}
