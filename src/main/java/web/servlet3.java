package web;

import java.io.File;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import metier.consultevoiture;


@WebServlet("/servlet3")
@MultipartConfig
public class servlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 consultevoiture C=new consultevoiture();
	     ajvoiture V=new ajvoiture();
	     int idd= Integer.parseInt( request.getParameter("id"));
	     String marque = (String)request.getParameter("marque");
	     String module= (String)request.getParameter("module");
	     String annee= (String)request.getParameter("annee");
	     String couleur= (String)request.getParameter("couleur");
	     String immatriculation= (String)request.getParameter("immatriculation");
	     String kilometrage= (String) request.getParameter("kilometrage");
	     Double prix= Double.parseDouble( request.getParameter("prix_par_jour"));
	     String carburant= (String)request.getParameter("carburant");
	     String transmission= (String)request.getParameter("transmission");
	     int nombreplaces= Integer.parseInt( request.getParameter("nombre_de_places"));
	     
	     String path = getServletContext().getRealPath("/") + "images";

	     File uploadDir = new File(path);
	     if (!uploadDir.exists()) uploadDir.mkdir();
	     Part filePart = request.getPart("image");
	     String image = filePart.getSubmittedFileName();

	     if (image != null && !image.isEmpty()) {
	    	    filePart.write(path + File.separator + image);
	    	} else {
	    	    
	    	    image = request.getParameter("old_image_name"); 
	    	}
	     String categorie= (String)request.getParameter("categorie");
	     V.setId(idd);
	     V.setMarque(marque);
	     V.setModel(module);
	     V.setAnnee(annee);
	     V.setCouleur(couleur);
	     V.setImmatriculation(immatriculation);
	     V.setKilometrage(kilometrage);
	     V.setPrix(prix);
	     V.setCarburant(carburant);
	     V.setTransmission(transmission);
	     V.setNbplaces(nombreplaces);
	     V.setImage(image);
	     V.setCategorie(categorie);
	     C.modifierrvoiture(V.getId(),V.getMarque(),V.getModel(),V.getAnnee(),V.getCouleur(),V.getImmatriculation(),V.getKilometrage(),V.getPrix(),V.getCarburant(),V.getTransmission(),V.getNbplaces(),V.getImage(),V.getCategorie());
	     response.sendRedirect("servlet2");
	     }

}
