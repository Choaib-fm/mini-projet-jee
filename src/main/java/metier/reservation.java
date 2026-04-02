package metier;

import java.util.Date;

public class reservation {
	private int idres;
	private int idvoiture;
	private int idclient;
	private Date datedebut;
	private Date datefin;
	private double prixtotal;
	private Date datereservation;
	public int getIdres() {
		return idres;
	}
	public void setIdres(int idres) {
		this.idres = idres;
	}
	public int getIdvoiture() {
		return idvoiture;
	}
	public void setIdvoiture(int idvoiture) {
		this.idvoiture = idvoiture;
	}
	public int getIdclient() {
		return idclient;
	}
	public void setIdclient(int idclient) {
		this.idclient = idclient;
	}
	public Date getDatedebut() {
		return datedebut;
	}
	public void setDatedebut(Date datedebut) {
		this.datedebut = datedebut;
	}
	public Date getDatefin() {
		return datefin;
	}
	public void setDatefin(Date datefin) {
		this.datefin = datefin;
	}
	public double getPrixtotal() {
		return prixtotal;
	}
	public void setPrixtotal(double prixtotal) {
		this.prixtotal = prixtotal;
	}
	public Date getDatereservation() {
		return datereservation;
	}
	public void setDatereservation(Date datereservation) {
		this.datereservation = datereservation;
	}
	
	
}
