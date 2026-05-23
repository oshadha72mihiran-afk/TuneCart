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
import songs.Song;
import songs.SongDBUtil;

/**
 * Servlet implementation class DisplaySongsServlet
 */
@WebServlet("/DisplaySongsServlet")
public class DisplaySongsServlet extends HttpServlet {
	  protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        ArrayList<Song> songList = SongDBUtil.getAllSongs();
	        request.setAttribute("songs", songList);
	        request.getRequestDispatcher("songs.jsp").forward(request, response);
	    }
	}
