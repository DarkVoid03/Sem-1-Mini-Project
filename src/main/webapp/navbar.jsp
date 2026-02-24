<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="true" %>

<hr class="nav-divider-top">

<table width="100%" class="navbar-table">
    <tr class="navbar-row">

        <!-- Removed navbar-right class -->
        <td align="right">
            <%
                String role1 = (String) session.getAttribute("role");
                String name = (String) session.getAttribute("name");
            %>

            <% if (name != null) { %>
                <span class="navbar-welcome">
                    Welcome, <b class="navbar-username"><%= name %></b>
                </span>
                <span class="nav-separator">|</span>
            <% } %>

            <% if ("admin".equals(role1)) { %>
                <a href="addStudent.jsp" class="nav-link admin-link">Add Student</a>
                <span class="nav-separator"></span>

                <a href="addBook.jsp" class="nav-link admin-link">Add Book</a>
                <span class="nav-separator"></span>

                <a href="viewRequests.jsp" class="nav-link admin-link">Requests</a>
                <span class="nav-separator"></span>

                <a href="viewIssuedBooks.jsp" class="nav-link admin-link">Borrowed Books</a>
                <span class="nav-separator"></span>
            <% } %>

            <% if ("student".equals(role1)) { %>
                <a href="ViewBooksServlet" class="nav-link student-link">Books</a>
                <span class="nav-separator"></span>

                <a href="ViewMyBooksServlet" class="nav-link student-link">My Books</a>
                <span class="nav-separator"></span>
            <% } %>

            <a href="logout.jsp" class="nav-link logout-link">Logout</a>
        </td>

    </tr>
</table>

<hr class="nav-divider-bottom">
