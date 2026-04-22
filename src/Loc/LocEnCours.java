package Loc;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class LocEnCours {

    //les attributs
    private ArrayList<Location> loc = new ArrayList<Location>();
    private final int prixunitare=70;
    private final int taarifRetard=100;

    //constructeur parametré
    public LocEnCours(ArrayList<Location> loc) {
        this.loc = loc;
    }

    //Constructeur non parametré
    public LocEnCours() {ArrayList<Location> loc = new ArrayList<Location>();}

    //les accesseurs


    public ArrayList<Location> getLoc() {
        return loc;
    }

    public void setLoc(ArrayList<Location> loc) {
        this.loc = loc;
    }

    @Override
    public String toString() {
        return "LocEnCours{" +
                "loc=" + loc +
                '}';
    }

    public void ajouterLoc(Parc p){
        Scanner s = new Scanner(System.in);
        Location l= new Location();
        System.out.println("Saisir Les coordonnees du client");
        l.saisirClient();
        System.out.println("Saisir Le Matricule de la vehicule que vous voulez louer");
        l.setNmat(Integer.parseInt(s.nextLine()));
        System.out.println("Saisir La valeur de votre avance");
        l.setAvance(Integer.parseInt(s.nextLine()));
        System.out.println("Saisir La date de debut de location");
        System.out.println("Jour : ");
        int j1=s.nextInt();
        System.out.println("Mois : ");
        int m1=s.nextInt();
        System.out.println("Année : ");
        int a1=s.nextInt();
        l.setDateDebut(new Date(a1-1900,m1-1,j1));
        System.out.println("Saisir La date de fin de location");
        System.out.println("Jour : ");
        int j2=s.nextInt();
        System.out.println("Mois : ");
        int m2=s.nextInt();
        System.out.println("Année : ");
        int a2=s.nextInt();
        l.setDateFin(new Date(a2-1900,m2-1,j2));
        long difference = l.getDateFin().getTime() - l.getDateDebut().getTime() ;
        //1000*60*60*24
        int nbjour = (int)(difference/(1000*60*60*24)) ;
        l.setPrix(nbjour*prixunitare);
        //recherche du vehicule ayant le matricule donné
        int i=0;
        int verif=0;
        while((i<p.getCars().size())&&(verif==0))
        {
            if (p.getCars().get(i).getMatricule()==l.getNmat())
            {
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
            if(p.getCars().get(i).getEtat().compareTo("Disponible")!=0)
            {
                System.out.println("Désolé la voiture est Non Disponible pour le moment !");
            }
            else if(l.getAvance()==0)
            {
                System.out.println("Vous devez introduire une avance !");
            }
            else
            {
                loc.add(l);
                p.getCars().get(i).setEtat("Loué");
                System.out.println("Location Ajouté Avec Succée !");

            }

        }
    }


    public void supprimerloc(int matr , int ncin , LocHistorique lh , Parc p)
    {
        Scanner s=new Scanner(System.in);
        int i=0;
        int verif=0;
        while((i<loc.size())&&(verif==0))
        {
            if (loc.get(i).getNmat()==matr)
            {
                verif=1;
            }
            else
            {
                i++;
            }
        }
        if (verif==0)
        {
            System.out.println("Location non existante ! Veuillez vérifier vos données");
        }
        else
        {
            lh.getHistorique().add(loc.get(i));
            loc.remove(i);
            Date aujourdhui= new Date(System.currentTimeMillis());
            long diff = (lh.getHistorique().get(i).getDateFin().getTime()) - (aujourdhui.getTime());
            if (diff<0)
            {
                lh.getDateRemise().add("Retard");
                int nbjour=(int)(diff/(1000*60*60*24)) ;
                System.out.println("Vue le retard effectué lors du remise de la véhicule louée vous devez payer 100dt pour chaque jour de retard , le montant que vous allez payer est : " + (nbjour*taarifRetard*(-1)) + "DT" );
                lh.getHistorique().get(i).setPrix(lh.getHistorique().get(i).getPrix()+(nbjour*taarifRetard*(-1)));
            }
            else
            {
                lh.getDateRemise().add("Pas De Retard");
            }
            System.out.println("Veuillez introduire l'etat de la vehicule SVP ! 1:Bon Etat 2:Besoin De Reparation ");
            int choix=s.nextInt();
            if (choix==1)
            {
                p.getCars().get(i).setEtat("Disponible");
                lh.getEtatRemise().add("Bon Etat");
            }
            else
            {
                p.getCars().get(i).setEtat("En Cours De Reparation");
                lh.getEtatRemise().add("Mauvais Etat");
            }

        }


    }


    public void afficherLoc()
    {
        for(int i=0;i<loc.size();i++)
        {
            System.out.println((i+1)+" > "+loc.get(i).toString()+"|");
        }
    }














}
