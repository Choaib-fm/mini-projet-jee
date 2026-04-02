package web;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import metier.consultevoiture;
import metier.voiture;
import web.ajvoiture;


@WebServlet("/servletgeer")
@MultipartConfig
public class servletgeer extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public servletgeer() {
        super();
        
    }

	
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		     consultevoiture C=new consultevoiture();
		     ajvoiture V=new ajvoiture();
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

		     filePart.write(path + File.separator + image);
		     String categorie= (String)request.getParameter("categorie");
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
		     C.ajoutervoiture(V.getMarque(),V.getModel(),V.getAnnee(),V.getCouleur(),V.getImmatriculation(),V.getKilometrage(),V.getPrix(),V.getCarburant(),V.getTransmission(),V.getNbplaces(),V.getImage(),V.getCategorie());
		     response.sendRedirect("servlet2");
		      
	}

}
