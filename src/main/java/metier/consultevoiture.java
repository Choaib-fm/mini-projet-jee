package metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class consultevoiture implements catalogueoperation {

	@Override
	public List<voiture> affichervoiture() {
		List<voiture> v=new ArrayList<voiture>();
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
	    String sql1="SELECT id_voiture,marque,modele,annee,couleur,immatriculation,kilometrage,prix_par_jour,carburant,transmission,nombre_places,image,categorie FROM voiture ";
	    try {
			Statement s=conn.createStatement();
			ResultSet RS=s.executeQuery(sql1);
			while(RS.next()) {
				voiture p=new voiture();
				p.setIdvoit(RS.getInt("id_voiture"));
				p.setMarque(RS.getString("marque"));
				p.setModel(RS.getString("modele"));
				p.setAnnee(RS.getString("annee"));
				p.setCouleur(RS.getString("couleur"));
				p.setImmatriculation(RS.getString("immatriculation"));
				p.setKilometrage(RS.getString("kilometrage"));
				p.setPrix(RS.getDouble("prix_par_jour"));
				p.setCarburant(RS.getString("carburant"));
				p.setTransmission(RS.getString("transmission"));
				p.setNbplaces(RS.getInt("nombre_places"));
				p.setImage(RS.getString("image"));
				p.setCategorie (RS.getString("categorie"));
				
				v.add(p);
				}
			
		
		return v;
	}
		catch(Exception e){
			 System.out.println(e.getMessage());
			 return null;
		}
	}

	@Override
	public void supprmirvoiture(int nb) {
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
		String sql = "DELETE FROM voiture WHERE id_voiture = " + nb + 
			      " AND NOT EXISTS (SELECT 1 FROM reservation WHERE reservation.id_voiture = voiture.id_voiture)";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, nb);
			ps.executeUpdate();
		}
			catch(Exception e){
				 System.out.println(e.getMessage());}
		
	}

	@Override
	public void ajoutervoiture(String marque,String model,String annee,String couleur,String  immatriculation,String kilometrage,double prix,String carburant,String transmission,int nbplaces,String image,String categorie) {
		
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
		String   sql2 = "INSERT INTO voiture (marque,modele,annee,couleur,immatriculation,kilometrage,prix_par_jour,carburant,transmission,nombre_places,image,categorie) VALUES ('"
				+ marque + "','" + model + "','" + annee + "','" + couleur + "','" + immatriculation + "','" + kilometrage + "',"
				+ prix + ",'" + carburant + "','" + transmission + "'," + nbplaces + ",'" + image + "','" + categorie + "')";
		try {
			Statement s=conn.createStatement();
			s.executeUpdate(sql2);
			
		}
			catch(Exception e){
				 System.out.println(e.getMessage());}
		
	}

	@Override
	public void modifierrvoiture(int idvoi,String marque,String model,String annee,String couleur,String immatriculation,String kilometrage,double prix,String carburant,String transmission,int nbplaces,String image,String categorie) {
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
		String  sql2 = "UPDATE voiture SET "
				+ "marque='" + marque + "',"
				+ "modele='" + model + "',"
				+ "annee='" + annee + "',"
				+ "couleur='" + couleur + "',"
				+ "immatriculation='" + immatriculation + "',"
				+ "kilometrage='" + kilometrage + "',"
				+ "prix_par_jour=" + prix + ","
				+ "carburant='" + carburant + "',"
				+ "transmission='" + transmission + "',"
				+ "nombre_places=" + nbplaces + ","
				+ "image='" + image + "',"
				+ "categorie='" + categorie + "' "
				+ "WHERE id_voiture=" + idvoi;
		try {
			Statement s=conn.createStatement();
			s.executeUpdate(sql2);
			
		}
			catch(Exception e){
				 System.out.println(e.getMessage());}
		
	
	}

	@Override
	public voiture recherchervoiture(int id) {
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
		String sql=" select * from voiture where id_voiture="+id ;
	  try {
		Statement s=conn.createStatement();
		ResultSet RS=s.executeQuery(sql);
			voiture p=new voiture();
			if(RS.next()) {
			p.setIdvoit(RS.getInt("id_voiture"));
			p.setMarque(RS.getString("marque"));
			p.setModel(RS.getString("modele"));
			p.setAnnee(RS.getString("annee"));
			p.setCouleur(RS.getString("couleur"));
			p.setImmatriculation(RS.getString("immatriculation"));
			p.setKilometrage(RS.getString("kilometrage"));
			p.setPrix(RS.getDouble("prix_par_jour"));
			p.setCarburant(RS.getString("carburant"));
			p.setTransmission(RS.getString("transmission"));
			p.setNbplaces(RS.getInt("nombre_places"));
			p.setImage(RS.getString("image"));
			p.setCategorie (RS.getString("categorie"));
			}

			
		
	
	return p;
}catch(Exception e){
		 System.out.println(e.getMessage());
		 return null;
	}

		
	}
	}


		

	/*@Override
	public void ajoutervoiture() {
		connectiondb x= new connectiondb();
		Connection conn= x.getConn();
		String sql=" insert into ";
		try {
			Statement s=conn.createStatement();
			s.executeUpdate(sql);
			
		}
			catch(Exception e){
				 System.out.println(e.getMessage());}
		
	*/
		
	












/* while(RS.next()) {
				voiture p=new voiture();
				p.setNom(RS.getString("V.NOM")) ;
				p.setPrix(RS.getDouble("V.PRIX"));
				p.setCategorie(RS.getString("V.CATEGORIE"));
				p.setBoitevitesse(RS.getString("V.BOITE_VITESSE"));
				p.setDescreption(RS.getString("V.DESCRIPTION"));
				p.setFabriquant(RS.getString("V.FABRIQUANT"));
				p.setModel(RS.getDate("V.MODUL"));
				v.add(p);
				}
			
		
		return v;
	}
		catch(Exception e){
			 System.out.println(e.getMessage());
			 return null;
		} */