package Loc;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class LocHistorique {

    private ArrayList<Location> historique = new ArrayList<Location>();
    private ArrayList<String> dateRemise = new ArrayList<String>();
    private ArrayList<String> etatRemise = new ArrayList<String>();




    public LocHistorique(ArrayList<Location> historique, ArrayList<String> dateRemise, ArrayList<String> etatRemise) {
        this.historique = historique;
        this.dateRemise = dateRemise;
        this.etatRemise = etatRemise;
    }

    public LocHistorique()
    {
        historique = new ArrayList<Location>();
        dateRemise = new ArrayList<String>();
        etatRemise = new ArrayList<String>();
    }


    public ArrayList<Location> getHistorique() {
        return historique;
    }

    public void setHistorique(ArrayList<Location> historique) {
        this.historique = historique;
    }

    public ArrayList<String> getDateRemise() {
        return dateRemise;
    }

    public void setDateRemise(ArrayList<String> dateRemise) {
        this.dateRemise = dateRemise;
    }

    public ArrayList<String> getEtatRemise() {
        return etatRemise;
    }

    public void setEtatRemise(ArrayList<String> etatRemise) {
        this.etatRemise = etatRemise;
    }


    @Override
    public String toString() {
        return "LocHistorique{" +
                "historique=" + historique +
                ", dateRemise=" + dateRemise +
                ", etatRemise=" + etatRemise +
                '}';
    }

    public void afficherHistorique()
    {
        for(int i=0;i<historique.size();i++)
        {
            System.out.println((i+1)+" > "+historique.get(i).toString()+"|"+dateRemise.get(i).toString()+"|"+etatRemise.get(i).toString()+"||");
        }
    }


    public void locationClient(int ncin,Parc p)
    {
        ArrayList<Integer> nummat=new ArrayList<Integer>();
        for(int i=0;i<historique.size();i++)
        {
            if (historique.get(i).getC().getCin()==ncin)
            {
                nummat.add(historique.get(i).getNmat());
            }

        }

        for(int i=0;i<nummat.size();i++)
        {
            for(int j=0 ;j<p.getCars().size();j++)
            {
                if(nummat.get(i)==p.getCars().get(j).getMatricule())
                {
                    System.out.println(p.getCars().get(j).toString());
                }
            }
        }

    }

    public void clientArisque()
    {
        for(int i=0;i<historique.size();i++)
        {
            if((dateRemise.get(i).compareTo("Retard")==0)||(etatRemise.get(i).compareTo("Mauvais Etat")==0))
            {
                System.out.println(historique.get(i).getC().toString());
            }
        }
    }

    public void revenuDate()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Saisir la premiere date :");
        System.out.println("Jour : ");
        int j1=s.nextInt();
        System.out.println("Mois : ");
        int m1=s.nextInt();
        System.out.println("Année : ");
        int a1=s.nextInt();
        Date date1=new Date(a1-1900,m1-1,j1);
        System.out.println("Saisir La deuxieme date");
        System.out.println("Jour : ");
        int j2=s.nextInt();
        System.out.println("Mois : ");
        int m2=s.nextInt();
        System.out.println("Année : ");
        int a2=s.nextInt();
        Date date2=new Date(a2-1900,m2-1,j2);
        int total=0;
        for(int i=0;i<historique.size();i++)
        {
            if((historique.get(i).getDateFin().compareTo(date1)>=0)&&(historique.get(i).getDateFin().compareTo(date2)<=0))
            {
                total+=historique.get(i).getPrix();
            }
        }

        System.out.println("Le revenue total pour la période donnée est :"+total);
    }

    public void locationDate()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Saisir la premiere date :");
        System.out.println("Jour : ");
        int j1=s.nextInt();
        System.out.println("Mois : ");
        int m1=s.nextInt();
        System.out.println("Année : ");
        int a1=s.nextInt();
        Date date1=new Date(a1-1900,m1-1,j1);
        System.out.println("Saisir La deuxieme date");
        System.out.println("Jour : ");
        int j2=s.nextInt();
        System.out.println("Mois : ");
        int m2=s.nextInt();
        System.out.println("Année : ");
        int a2=s.nextInt();
        Date date2=new Date(a2-1900,m2-1,j2);
        int nbloc=0;
        for(int i=0;i<historique.size();i++)
        {
            if((historique.get(i).getDateFin().compareTo(date1)>=0)&&(historique.get(i).getDateFin().compareTo(date2)<=0))
            {
                nbloc++;
            }
        }

        System.out.println("Le nombre total des locations pendant le période donnée est : "+nbloc);
    }





}



