package com.library.controller;

import com.library.dao.DBConnection;
import com.library.dao.EmailUtil;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement check = con.prepareStatement(
                "SELECT id FROM users WHERE email=?"
            );
            check.setString(1, email);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                response.sendRedirect("forgotPassword.jsp?error=EmailNotFound");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET otp=? WHERE email=?"
            );
            ps.setString(1, otp);
            ps.setString(2, email);
            ps.executeUpdate();

            String subject = "Library Password Reset OTP";
            String body =
                    "Dear User,\n\n" +
                    "Your OTP for resetting your password is: " + otp + "\n\n" +
                    "Do not share this OTP with anyone.\n\n" +
                    "Regards,\nLibrary Management System";

            EmailUtil.sendEmail(email, subject, body);

            response.sendRedirect("resetPassword.jsp?email=" + email);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("forgotPassword.jsp?error=ServerError");
        }
    }
}

