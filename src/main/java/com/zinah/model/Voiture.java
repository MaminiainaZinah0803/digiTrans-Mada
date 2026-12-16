package com.zinah.model;

public class Voiture {
    private int id;
    private int numero;
    private int capacite;

    
    public Voiture(int id, int numero, int capacite) {
        this.id = id;
        this.numero = numero;
        this.capacite = capacite;
    }

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

   
    public String getAffichage() {
        return "Voiture n°" + numero + " (" + capacite + " places)";
    }
}
