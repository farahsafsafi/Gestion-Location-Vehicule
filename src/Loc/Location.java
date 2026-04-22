package Loc;

import java.util.Date;
import java.util.Scanner;

public class Location {

    //les attributs de la classe location
    private int nmat;
    private Client c;
    private int prix;
    private int avance;
    private Date dateDebut;
    private Date dateFin;


    //Le constructeur parametré
    public Location(int nmat, Client c, int prix, int avance, Date dateDebut, Date dateFin) {
        this.nmat= nmat;
        this.c = c;
        this.prix = prix;
        this.avance = avance;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    //Le constructeur non parametré
    public Location()
    {
        nmat=0;
        c=new Client();
        prix=0;
        avance=0;
        dateDebut = new Date();
        dateFin = new Date();

    }

    // les accesseurs


    public int getNmat() {
        return nmat;
    }

    public void setNmat(int nmat) {
        this.nmat = nmat;
    }

    public Client getC() {
        return c;
    }

    public void setC(Client c) {
        this.c = c;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getAvance() {
        return avance;
    }

    public void setAvance(int avance) {
        this.avance = avance;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    //la methode toString


    @Override
    public String toString() {
        return "Location{" +
                "nmat=" + nmat +
                ", c=" + c +
                ", prix=" + prix +
                ", avance=" + avance +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                '}';
    }

    public void saisirClient()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Saisir Votre Cin ");
        c.setCin(Integer.parseInt(s.nextLine()));
        System.out.println("Saisir Votre Nom ");
        c.setNom(s.nextLine());
        System.out.println("Saisir Votre Prenom ");
        c.setPrenom(s.nextLine());
        System.out.println("Saisir Votre Adresse");
        c.setAdr(s.nextLine());
    }
}
