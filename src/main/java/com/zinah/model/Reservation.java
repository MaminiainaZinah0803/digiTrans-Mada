package com.zinah.model;
import java.time.LocalDate;

public class Reservation{
	private int id;
	private String nom;
	private String prenom;
	private int effectif;
	private String villeDepart;
	private String villeDestination;
	private String heureDepart;
	private LocalDate dateReservation;
	 private Integer trajetId;
    	private Integer voitureId;
    	private Integer prixTotal;
	public Reservation(){
	}
	public Reservation(String nom, String prenom, int effectif, String villeDepart, String villeDestination, String heureDepart, LocalDate dateReservation){
		this.nom = nom;
		this.prenom = prenom;
		this.effectif = effectif;
		this.villeDepart = villeDepart;
		this.villeDestination = villeDestination;
		this.heureDepart = heureDepart;
		this.dateReservation = dateReservation;

	}
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}
	public String getNom(){
		return nom;
	}
	public void setNom(String nom){
		this.nom = nom;
	}
	public String getPrenom(){
		return prenom;
	}
	public void setPrenom(String prenom){
		this.prenom = prenom;
	}
	public int getEffectif(){
		return effectif;
	}
	public void setEffectif(int effectif){
		this.effectif = effectif;
	}
	public String getVilleDepart(){
		return villeDepart;
	}
	public void setVilleDepart(String villeDepart){
		this.villeDepart = villeDepart;
	}
	public String getVilleDestination(){
		return villeDestination;
	}
	public void setVilleDestination(String villeDestination){
		this.villeDestination = villeDestination;
	}
	public String getHeureDepart(){
		return heureDepart;
	}
	public void setHeureDepart(String heureDepart){
		this.heureDepart = heureDepart;
	}
	public LocalDate getDateReservation(){
		return dateReservation;
	}
	public void setDateReservation(LocalDate dateReservation){
		this.dateReservation = dateReservation;
	}
	    public Integer getTrajetId() {
        return trajetId;
    	}

   	 public void setTrajetId(Integer trajetId) {
        this.trajetId = trajetId;
    	}

   	 public Integer getVoitureId() {
        return voitureId;
    	}

    	public void setVoitureId(Integer voitureId) {
        this.voitureId = voitureId;
    	}

    	public Integer getPrixTotal() {
        return prixTotal;
    	}

    	public void setPrixTotal(Integer prixTotal) {
        this.prixTotal = prixTotal;
    	}
}
