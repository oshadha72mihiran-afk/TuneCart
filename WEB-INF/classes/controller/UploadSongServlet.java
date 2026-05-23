package controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import DBconnection.DBConnection;
import songs.Song;
import songs.SongDBUtil;

/**
 * Servlet implementation class UploadSongServlet
 */
@MultipartConfig
@WebServlet("/UploadSongServlet")
public class UploadSongServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String artist = request.getParameter("artist");
        double price = Double.parseDouble(request.getParameter("price"));

        Part filePart = request.getPart("file");
        if (filePart == null || filePart.getSubmittedFileName().isEmpty()) {
            response.getWriter().println("<script>alert('No file selected!'); window.location='insertSong.jsp';</script>");
            return;
        }

        String fileName = filePart.getSubmittedFileName().replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
        String uploadPath = getServletContext().getRealPath("/songs");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String filePath = uploadPath + File.separator + fileName;
        try (InputStream input = filePart.getInputStream()) {
            Files.copy(input, new File(filePath).toPath());
        }

        String relativePath = "songs/" + fileName;
        Song song = new Song(0, title, artist, relativePath, price);

        boolean saved = SongDBUtil.saveSong(song);
        if (saved) {
            response.getWriter().println("<script>alert('Song uploaded successfully!'); window.location='GetAllServelet_Ishani';</script>");
        } else {
            response.getWriter().println("<script>alert('Upload failed!'); window.location='insertSong.jsp';</script>");
        }
    }
}