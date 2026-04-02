package metier;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class test {

	public test() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   consultevoiture con =new consultevoiture();
   List<voiture> v=con.affichervoiture();
   if(v!=null) {
   for(int i = 0;i<v.size();i++) {
	   voiture r=v.get(i);
	   System.out.println("_______________________________________________________________________________");
	   System.out.println("");
	   System.out.println("");
		System.out.printf("marque :"+r.getMarque()+"| modul :"+r.getModel()+"| annee :"+r.getAnnee()+
				"| couluer :"+r.getCouleur()+ "| immatriculation:"+r.getImmatriculation()+"| kilometrage :"
						+r.getKilometrage()+ "|  prix par jour :"+r.getPrix()+ "|  carburent :"+r.getCarburant()+ 
						"|  transmisssion :"+r.getTransmission()+ "|  nombre de places :"+r.getNbplaces()+ "|  image :"+r.getImage()+ "|  categorie :"+r.getCategorie());
		System.out.println("");
		System.out.println("");
   }
    
	}
	else {
	    System.out.println("La liste est vide ou erreur de connexion");
	}
  }
}
