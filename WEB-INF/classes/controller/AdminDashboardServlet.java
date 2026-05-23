package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import user.User;
import user.UserDBUtil;

/**
 * Servlet implementation class AdminDashboardServlet
 */
@WebServlet("/admin")
public class AdminDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userType = (String) request.getSession().getAttribute("userType");

        if (!"admin".equalsIgnoreCase(userType)) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<User> allUsers = UserDBUtil.getAllUsers();
        request.setAttribute("userList", allUsers);
        request.getRequestDispatcher("useraccount.jsp").forward(request, response);
    }
}