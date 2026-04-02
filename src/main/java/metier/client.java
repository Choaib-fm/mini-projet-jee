package metier;

import java.util.Date;

public class client {

	private int idclient;
	private String nom;
	private String prenom;
	private String email;
	private String telephone;
	private String adresse;
	private String numpermis;
	private String motdepasse;
	private Date dateinscreption;
	private String role;
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getIdclient() {
		return idclient;
	}
	public void setIdclient(int idclient) {
		this.idclient = idclient;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getNumpermis() {
		return numpermis;
	}
	public void setNumpermis(String numpermis) {
		this.numpermis = numpermis;
	}
	public String getMotdepasse() {
		return motdepasse;
	}
	public void setMotdepasse(String motdepasse) {
		this.motdepasse = motdepasse;
	}
	public Date getDateinscreption() {
		return dateinscreption;
	}
	public void setDateinscreption(Date dateinscreption) {
		this.dateinscreption = dateinscreption;
	}

	
}