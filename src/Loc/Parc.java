package Loc;
import java.util.ArrayList; // import the ArrayList class
import java.util.Collections;
import java.util.Scanner;


public class Parc {

    //Defintion de l'arraylist des véhicules
    private ArrayList<Vehicule> cars = new ArrayList<Vehicule>();

    //Constructeur parametré

    public Parc(ArrayList<Vehicule> cars) {
        this.cars = cars;
    }

    //COnstructeur non parametré
    public Parc() {
        cars = new ArrayList<Vehicule>();
    }

    //Les accesseurs

    public ArrayList<Vehicule> getCars() {
        return cars;
    }

    public void setCars(ArrayList<Vehicule> cars) {
        this.cars = cars;
    }

    //ToString pour afficher les attributs de la classe
    @Override
    public String toString() {
        return "Parc{" +
                "cars=" + cars +
                '}';
    }

    //Methode d'affichage
    public void afficherVehicule()
    {
        for(int i=0;i<cars.size();i++)
        {
            System.out.println((i+1)+" > "+cars.get(i).toString()+"|");
        }
    }

    //La methode d'ajout d'une vehicule dans l'arraylist
    public void ajouterVehicule()
    {
        Scanner s = new Scanner(System.in);
        Vehicule voiture=new Vehicule();
        System.out.println("Saisir Le Matricule de la voiture");
       // voiture.setMatricule(s.nextInt());
        voiture.setMatricule(Integer.parseInt(s.nextLine()));
        System.out.println("Saisir Le Constructeur de la voiture");
        voiture.setConstructeur(s.nextLine());
        System.out.println("Saisir La Marque de la voiture");
        voiture.setMarque(s.nextLine());
        System.out.println("Saisir L'etat de la voiture");
        voiture.setEtat(s.nextLine());

        cars.add(voiture);
        System.out.println("Vehicule ajouté avec succée ! ");
    }
    //La methode de supression d'une vehicule a partir de son matricule
    public void supprimerVehicule(int mat)
    {
        int i=0;
        int verif=0;
        while((i<cars.size())&&(verif==0))
        {
            if (cars.get(i).getMatricule()==mat)
            {
                cars.remove(i);
                verif=1;
            }
            else
            {
                i++;
            }
        }

        if (verif==0)
        {
            System.out.println("Véhicule non existante !");
        }
        else
        {
            System.out.println("Véhicule supprimée avec succée !");
        }
    }

    //La methode de modification de l'etat d'une vehicule a partir de son matricule

    public void modifierEtat(int mat,String e)
    {
        int i=0;
        int verif=0;
        while((i<cars.size())&&(verif==0))
        {
            if (cars.get(i).getMatricule()==mat)
            {
                cars.get(i).setEtat(e);
                verif=1;
            }
            else
            {
                i++;
            }
        }

        if (verif==0)
        {
            System.out.println("Véhicule non existante !");
        }
        else
        {
            System.out.println("Etat modifié avec succée !");
        }
    }

    public void afficherLoue()
    {
        System.out.println("Les véhicules loués sont : ");
        for(int i=0;i<cars.size();i++)
        {
            if(cars.get(i).getEtat().compareTo("Loué")==0)
                System.out.println(cars.get(i).toString());
        }
    }

    public void afficherReparation()
    {
        System.out.println("Les véhicules en cours de réparation sont : ");
        for(int i=0;i<cars.size();i++)
        {
            if(cars.get(i).getEtat().compareTo("En Cours De Reparation")==0)
                System.out.println(cars.get(i).toString());
        }
    }

    public void afficherDisponible()
    {
        System.out.println("Les véhicules disponibles sont : ");
        for(int i=0;i<cars.size();i++)
        {
            if(cars.get(i).getEtat().compareTo("Disponible")==0)
                System.out.println(cars.get(i).toString());
        }
    }


}
