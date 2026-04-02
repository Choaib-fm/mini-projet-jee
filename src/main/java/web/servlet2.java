package web;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import metier.consultevoiture;
import metier.voiture;

/**
 * Servlet implementation class servlet2
 */
@WebServlet("/servlet2")
@MultipartConfig
public class servlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		consultevoiture C = new consultevoiture();
	
	    List<voiture> liste = C.affichervoiture();

	    request.setAttribute("listevoiture",liste);

	    request.getRequestDispatcher("consulte_voiture.jsp").forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		
		int id = Integer.parseInt(request.getParameter("id"));
		String action = request.getParameter("action");

		if ("modefier".equals(action)) {
			consultevoiture C = new consultevoiture();
			voiture v=(voiture)C.recherchervoiture(id);
			request.setAttribute("car",v);
			 request.getRequestDispatcher("modifier.jsp").forward(request,response);
        }
		else if ("supprimer".equals(action)) {
			consultevoiture C = new consultevoiture();
			C.supprmirvoiture(id);
			response.sendRedirect("servlet2");
		}
			 
			 
			
			  
		 
		
	}

}
