package ishani;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



/**
 * Servlet implementation class Ishani_Delete_Servlet
 */
@WebServlet("/Ishani_Delete_Servlet")
public class Ishani_Delete_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id=request.getParameter("id");
		boolean isTrue;
		isTrue=Ishani_OnlineMusicStore_Control.deletedata(id);
		
		if(isTrue==true) {
			String alertMessage="Data Delete Successful";
			response.getWriter().println("<script>alert('"+alertMessage+"');"+"window.location.href='GetAllServelet_Ishani';</script>");
		}
		else {
			List<Ishani_OnlineMusicStore_Model> songDetails=Ishani_OnlineMusicStore_Control.getById(id);
			request.setAttribute(id, songDetails);
			
			RequestDispatcher dispatcher=request.getRequestDispatcher("Ishani_wrong.jsp");
			dispatcher.forward(request, response);
		}
		
	}

}
