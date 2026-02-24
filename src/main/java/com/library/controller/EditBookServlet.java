package com.library.controller;

import com.library.dao.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EditBookServlet")
public class EditBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        int available = Integer.parseInt(request.getParameter("available"));
        int borrowDays = Integer.parseInt(request.getParameter("borrow_days"));

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE books SET title=?, author=?, category=?, available=?, borrow_days=? WHERE id=?")) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, available);
            ps.setInt(5, borrowDays);
            ps.setInt(6, id);

            ps.executeUpdate();

            response.sendRedirect("ViewBooksServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("editBook.jsp?id=" + id + "&error=true");
        }
    }
}
