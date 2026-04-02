package metier;


import java.util.List;

public interface catalogueoperation {

	
	public List<voiture> affichervoiture();
	public void supprmirvoiture(int nb);
	public void ajoutervoiture(String marque,String model,String annee,String couleur,String immatriculation,String kilometrage,double prix,String carburant,String transmission,int nbplaces,String image,String categorie);
	public void modifierrvoiture(int idvoi,String marque,String model,String annee,String couleur,String immatriculation,String kilometrage,double prix,String carburant,String transmission,int nbplaces,String image,String categorie);
	public voiture recherchervoiture(int id);
}
