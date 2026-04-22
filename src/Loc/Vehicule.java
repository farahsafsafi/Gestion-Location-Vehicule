package Loc;

import java.util.Scanner;

public class Vehicule {

    //Definition des attributs de la classe
    private int matricule;
    private String constructeur ;
    private String marque ;
    private String etat ;

    //Le constructeur parametré

    public Vehicule(int matricule, String constructeur, String marque, String etat) {
        this.matricule = matricule;
        this.constructeur = constructeur;
        this.marque = marque;
        this.etat = etat;
    }

    //Le constructeur non parametré
    public Vehicule() {
        matricule = 0;
        constructeur = "";
        marque = "";
        etat = "";
    }

    //Les accesseurs
    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getConstructeur() {
        return constructeur;
    }

    public void setConstructeur(String constructeur) {
        this.constructeur = constructeur;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    //ToString pour afficher les methodes
    @Override
    public String toString() {
        return "Vehicule{" +
                "matricule=" + matricule +
                ", constructeur='" + constructeur + '\'' +
                ", marque='" + marque + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }

    public void saisirVehicule()
    {
        Scanner s=new Scanner(System.in);
        Vehicule v=new Vehicule();
        System.out.println("Saisir La Matricule ");
        v.setMatricule(Integer.parseInt(s.nextLine()));
        System.out.println("Saisir Le Constructeur ");
        v.setConstructeur(s.nextLine());
        System.out.println("Saisir La Marque ");
        v.setMarque(s.nextLine());
        System.out.println("Saisir Létat");
        v.setEtat(s.nextLine());
    }
}
