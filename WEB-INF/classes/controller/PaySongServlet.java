package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DBconnection.DBConnection;
import songs.Song;
import songs.SongDBUtil;

/**
 * Servlet implementation class PaySongServlet
 */
@WebServlet("/PaySongServlet")
public class PaySongServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String songId = request.getParameter("songId");
        Song song = SongDBUtil.getSongById(Integer.parseInt(songId));

        if (song != null) {
            request.setAttribute("songId", song.getId());
            request.setAttribute("songTitle", song.getTitle());
            request.setAttribute("songArtist", song.getArtist());
            request.setAttribute("songPrice", song.getPrice());
            request.getRequestDispatcher("pay.jsp").forward(request, response);
        } else {
            response.getWriter().println("<script>alert('Song not found!'); window.location='home.jsp';</script>");
        }
    }
}