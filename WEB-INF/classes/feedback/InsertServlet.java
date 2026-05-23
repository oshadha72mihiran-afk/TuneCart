package feedback;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class InsertServlet
 */

public class InsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	 

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		 String userIdStr = request.getParameter("userId");
	     String songIdStr = request.getParameter("songId");
	     String type = request.getParameter("type");
	     String ratingStr = request.getParameter("rating");
	     String comment = request.getParameter("comment");
	     
	     
	     try {
	            // Convert Strings to integers
	            int userId = Integer.parseInt(userIdStr);
	            int songId = Integer.parseInt(songIdStr);
	            int rating = Integer.parseInt(ratingStr);
	            

	            // Call insertdata with correct types
	            boolean isTrue = FeedbackControl.insertdata(userId, songId,type, rating, comment);

	            if (isTrue == true) {
	                String alertMessage = "Data Insert Successful";
	                response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='OmiGetAllServlet'</script>");
	            } else {
	                RequestDispatcher dis2 = request.getRequestDispatcher("wrong1.jsp");
	                dis2.forward(request, response);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
	            dis2.forward(request, response);
	        }
	    }
	}