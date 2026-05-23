package controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import user.User;
import user.UserDBUtil;

/**
 * Servlet implementation class InsertUserPopupServlet
 */
@WebServlet("/insertUserPopup")
public class InsertUserPopupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data from request
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        int age = Integer.parseInt(request.getParameter("age"));
        String address = request.getParameter("address");
        Date dob = Date.valueOf(request.getParameter("dob"));
        String nic = request.getParameter("nic");
        String userType = request.getParameter("userType");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        


        // Check for duplicate email
        if (UserDBUtil.emailExists(email)) {
            response.getWriter().println("<script>alert('Email already exists!'); window.location='admin';</script>");
            return;
        }

        // Create user object
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setAge(age);
        user.setAddress(address);
        user.setDob(dob);
        user.setNic(nic);
        user.setUserName(username);
        user.setPassword(password);
        user.setUserType(userType);

        // Insert user
        boolean success = UserDBUtil.insertUserFromAdmin(user);

        if (success) {
            response.sendRedirect("admin");
        } else {
            response.getWriter().println("<script>alert('Failed to insert user!'); window.location='admin';</script>");
        }
    }
}