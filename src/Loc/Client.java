package Loc;

import java.util.Scanner;

public class Client {

    //La définition des attributs de la classe
    private int cin;
    private String nom ;
    private String prenom;
    private String adr;

    //Le constructeur paramétré

    public Client(int cin, String nom, String prenom, String adr) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.adr = adr;
    }

    //Le constructeur non paramétré

    public Client() {
        cin = 0;
        nom = "";
        prenom ="";
        adr ="";
    }

    //Les accesseurs

    public int getCin() {
        return cin;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdr() {
        return adr;
    }

    public void setCin(int cin) {
        this.cin = cin;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAdr(String adr) {
        this.adr = adr;
    }




    //ToString pour afficher les attributs
    @Override
    public String toString() {
        return "Client{" +
                "cin=" + cin +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adr='" + adr + '\'' +
                '}';
    }
}
