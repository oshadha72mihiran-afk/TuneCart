package feedback;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class OmiDeleteServlet
 */

public class OmiDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	
	
	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String id=request.getParameter("idfeedback");
		boolean isTrue;
		
		
		isTrue=FeedbackControl.deletedata(id);
		
		   if (isTrue == true) {
               String alertMessage = "Data Delete Successful";
               response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='OmiGetAllServlet'</script>");
           } else {
               List<FeedbackModel> feedbackDetails = FeedbackControl.getById(id);
               
             request.setAttribute("feedbackDetails", feedbackDetails);
             
             RequestDispatcher dispacher = request.getRequestDispatcher("wrong.jsp");
	            dispacher.forward(request, response);
             
             
           }

	
	
	
	
	}

}
