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
import songs.Song;
import songs.SongDBUtil;
import user.User;
import user.UserDBUtil;

/**
 * Servlet implementation class ProfileServlet
 */
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
	
	 private static final long serialVersionUID = 1L;

	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String email = (String) request.getSession().getAttribute("userEmail");

	        ArrayList<Song> songList = SongDBUtil.getAllSongs();
	        ArrayList<Integer> purchasedSongIds = PurchaseDBUtil.getPurchasedSongs(email);
	        User user = UserDBUtil.getUserByEmail(email);

	        request.setAttribute("songs", songList);
	        request.setAttribute("purchasedSongs", purchasedSongIds);
	        request.setAttribute("user", user);

	        request.getRequestDispatcher("profile.jsp").forward(request, response);
	    }
	}