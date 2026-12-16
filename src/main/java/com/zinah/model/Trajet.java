package com.zinah.model;

public class Trajet {
    private int id;
    private String villeDepart;
    private String villeDestination;
    private int prix;
    private String duree;

    
    public Trajet(int id, String villeDepart, String villeDestination, int prix, String duree) {
        this.id = id;
        this.villeDepart = villeDepart;
        this.villeDestination = villeDestination;
        this.prix = prix;
        this.duree = duree;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVilleDepart() { return villeDepart; }
    public void setVilleDepart(String villeDepart) { this.villeDepart = villeDepart; }

    public String getVilleDestination() { return villeDestination; }
    public void setVilleDestination(String villeDestination) { this.villeDestination = villeDestination; }

    public int getPrix() { return prix; }
    public void setPrix(int prix) { this.prix = prix; }

    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }

    
    public String getAffichage() {
        return villeDepart + " → " + villeDestination + " (" + prix + " Ar, " + duree + ")";
    }
}
