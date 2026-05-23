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

import DBconnection.DBConnection;
import songs.PurchaseDBUtil;

/**
 * Servlet implementation class ConfirmPaymentServlet
 */
@WebServlet("/ConfirmPaymentServlet")
public class ConfirmPaymentServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String songId = request.getParameter("songId");
	        String userEmail = (String) request.getSession().getAttribute("userEmail");

	        // 💳 Form data
	        String cardNumber = request.getParameter("cardNumber");
	        String cardName = request.getParameter("cardName");
	        String expiry = request.getParameter("expiry");
	        String cvv = request.getParameter("cvv");

	        boolean success = PurchaseDBUtil.addPurchase(userEmail, Integer.parseInt(songId), cardNumber, cardName, expiry, cvv);

	        if (success) {
	            ArrayList<Integer> purchasedSongs = PurchaseDBUtil.getPurchasedSongs(userEmail);
	            request.getSession().setAttribute("purchasedSongs", purchasedSongs);
	            response.setContentType("text/html");
	            response.getWriter().println("<script>alert('Payment successful!'); window.location='profile';</script>");
	        } else {
	            response.setContentType("text/html");
	            response.getWriter().println("<script>alert('Payment failed. Try again!'); window.location='pay.jsp';</script>");
	        }
	    }
	}