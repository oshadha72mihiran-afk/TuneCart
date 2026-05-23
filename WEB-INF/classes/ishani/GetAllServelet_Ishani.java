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
 * Servlet implementation class GetAllServelet_Ishani
 */
@WebServlet("/GetAllServelet_Ishani")
public class GetAllServelet_Ishani extends HttpServlet {
private static final long serialVersionUID = 1L;
 
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		List <Ishani_OnlineMusicStore_Model> allSongs=Ishani_OnlineMusicStore_Control.getAllSongs();
		request.setAttribute("allSongs",allSongs);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("Ishani_Display.jsp");
		dispatcher.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}
	

}