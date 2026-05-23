package ishani;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;


/**
 * Servlet implementation class Ishani_Update_Servlet
 */
@WebServlet("/Ishani_Update_Servlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 1,  // 1MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 15     // 15MB
)
public class Ishani_Update_Servlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Directory where uploaded files will be saved
    private static final String UPLOAD_DIR = "uploads";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String song_Title = request.getParameter("title");
        String artist = request.getParameter("artist");
        String price = request.getParameter("price");

        String filePath = request.getParameter("file_Path"); // fallback if no file uploaded

        // File upload logic
        Part filePart = request.getPart("file_Path");
        String uploadedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        if (uploadedFileName != null && !uploadedFileName.isEmpty()) {
            String applicationPath = request.getServletContext().getRealPath("");
            String uploadPath = applicationPath + File.separator + UPLOAD_DIR;

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            String fullSavePath = uploadPath + File.separator + uploadedFileName;
            filePart.write(fullSavePath);

            // Save relative path to DB
            filePath = UPLOAD_DIR + "/" + uploadedFileName;
        }

        boolean isTrue = Ishani_OnlineMusicStore_Control.updatedata(id, song_Title, artist, price, filePath);

        if (isTrue) {
            List<Ishani_OnlineMusicStore_Model> songdetails = Ishani_OnlineMusicStore_Control.getById(id);
            request.setAttribute("songdetails", songdetails);

            String alertMessage = "Data Update Successful";
            response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='GetAllServelet_Ishani';</script>");
        } else {
            RequestDispatcher dis2 = request.getRequestDispatcher("Ishani_wrong.jsp");
            dis2.forward(request, response);
        }
    }
}