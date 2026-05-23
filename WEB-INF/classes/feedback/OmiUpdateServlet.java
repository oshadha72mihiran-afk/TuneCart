package feedback;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class OmiUpdateServlet
 */

public class OmiUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 String id = request.getParameter("idfeedback");
		 String userIdStr = request.getParameter("userId");
	     String songIdStr = request.getParameter("songId");
	     String type = request.getParameter("type");
	     String ratingStr = request.getParameter("rating");
	     String comment = request.getParameter("comment");
	    
		
	     int idfeedback = Integer.parseInt(id);
	     int userId = Integer.parseInt(userIdStr);
	     int songId = Integer.parseInt(songIdStr);
	     int rating = Integer.parseInt(ratingStr);

	     // Call update method with actual data
	     boolean isTrue = FeedbackControl.updatedata(idfeedback, userId, songId, type, rating, comment);
	     
	     if (isTrue == true) {
	    	 
	    	 List<FeedbackModel> feedback = FeedbackControl.getById(id);
	    	 request.setAttribute("feedback", feedback);
	    	 
	    	 
             String alertMessage = "Data Updated Successful";
             response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='OmiGetAllServlet'</script>");
         } else {
             RequestDispatcher dis2 = request.getRequestDispatcher("wrong1.jsp");
             dis2.forward(request, response);
         }
		
	}

}
