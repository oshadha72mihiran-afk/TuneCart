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
 * Servlet implementation class UpdateUserPopupServlet
 */

public class UpdateUserPopupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        int age = Integer.parseInt(request.getParameter("age"));
        String address = request.getParameter("address");
        Date dob = Date.valueOf(request.getParameter("dob"));
        String nic = request.getParameter("nic");
        String userType = request.getParameter("userType");

        User user = new User(id, email, "", name, age, address, dob, nic, userType);
        boolean updated = UserDBUtil.updateUserFromAdmin(user);

        if (updated) {
            response.sendRedirect("admin");
        } else {
            response.getWriter().println("<script>alert('Update failed!'); window.location='admin';</script>");
        }
    }
}
