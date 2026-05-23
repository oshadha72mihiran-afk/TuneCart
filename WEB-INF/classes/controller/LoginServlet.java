package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DBconnection.DBConnection;
import login.Login;
import login.LoginDBUtil;
import songs.PurchaseDBUtil;
import user.User;
import user.UserDBUtil;

/**
 * Servlet implementation class LoginServlet
 */

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;

	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
		        throws ServletException, IOException {

		    String email = request.getParameter("email");
		    String password = request.getParameter("password");

		    Login login = new Login(email, password);
		    boolean isValid = LoginDBUtil.validate(login);

		    if (isValid) {
		        User user = UserDBUtil.getUserByEmail(email); // get full user
		        if (user != null) {
		            HttpSession session = request.getSession();
		            session.setAttribute("userEmail", email);
		            session.setAttribute("userId", user.getId());
		            session.setAttribute("userType", user.getUserType());

		            ArrayList<Integer> purchasedSongs = PurchaseDBUtil.getPurchasedSongs(email);
		            session.setAttribute("purchasedSongs", purchasedSongs);

		            if ("admin".equalsIgnoreCase(user.getUserType())) {
		                response.sendRedirect("admin");
		            }else if ("artist".equalsIgnoreCase(user.getUserType())) {
	                    response.sendRedirect("GetAllServelet_Ishani"); // ✅ redirect artist to this servlet
	                }else {
		                response.sendRedirect("home.jsp");
		            }
		        } else {
		            response.getWriter().println("<script>alert('User retrieval failed.'); window.location='login.jsp';</script>");
		        }
		    } else {
		        response.getWriter().println("<script>alert('Invalid email or password!'); window.location='login.jsp';</script>");
		    }
		}
}