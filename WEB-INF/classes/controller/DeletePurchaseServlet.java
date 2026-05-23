package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DBconnection.DBConnection;
import songs.PurchaseDBUtil;

/**
 * Servlet implementation class DeletePurchaseServlet
 */
@WebServlet("/DeletePurchaseServlet")
public class DeletePurchaseServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String songId = request.getParameter("songId");
	        String userEmail = (String) request.getSession().getAttribute("userEmail");

	        PurchaseDBUtil.deletePurchase(userEmail, Integer.parseInt(songId));
	        request.getSession().removeAttribute("purchasedSongs");

	        response.sendRedirect("profile");
	    }
	}