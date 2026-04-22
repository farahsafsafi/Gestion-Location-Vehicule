import Loc.LocEnCours;
import Loc.LocHistorique;
import Loc.Location;
import Loc.Parc;

import java.util.Scanner;

import static java.awt.SystemColor.menu;

public class Main {
    public static void main(String[] args) {


        Scanner s=new Scanner(System.in);
        Parc parc = new Parc();
        LocEnCours location = new LocEnCours();
        LocHistorique historique = new LocHistorique();
        int choix=0;
        menu :


        System.out.println("                              * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *                              \n");
        System.out.println("                          _______________________________________________________________________________________________________________                          \n");
        System.out.println("                          |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
        System.out.println("                          |* * * *                                                                                               * * * *|                          \n");
        System.out.println("                          |* * *                                                                                                   * * *|                          \n");
        System.out.println("                          |* *                                                                                                       * *|                          \n");
        System.out.println("                          |*                                               *|  ***    *|      *|  ***                                  *|                          \n");
        System.out.println("   * * * * *  * * * *|    |*                                               *|  *| *    *|    *|   *| *                                 *|    |* * * * *  * * * * *  \n");
        System.out.println("   * * * * *  * * * *|    |*                                           *|  *|  *|***    *|  *|    *|***                                *|    |* * * * *  * * * * *  \n");
        System.out.println("  |                       |*                                           *****|  *|   *     *       *|   *                               *|                        | \n");
        System.out.println("  |                       |* *                                                                                                       * *|                        | \n");
        System.out.println("  |                       |* * *                                                                                                   * * *|                        | \n");
        System.out.println("  |                       |* * * *                                                                                               * * * *|                        | \n");
        System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                        | \n");
        System.out.println("  |                       _______________________________________________________________________________________________________________                        | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |       * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *        |  \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println ("    |                                                                                                                                                          | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("       |                                           ~   B I N V E N U E  D A N S  N O T R E   A P P L I C A T I O N     ~                                    | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("    |                                                             (Made  by Farah Safsafi & Salma Karaa )                                                     | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("       |                                                       1) GESTION DU PARC DE L AGENCE                                                               | \n");
        System.out.println("      |                                                                                                                                                      |  \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |                                                            2) GESTION LOCATION                                                                               | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("       |                                                       3) STATISTIQUES                                                                              | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("  |                                                                                                                                                              |  \n");
        System.out.println("  |                                                            4) QUITTER                                                                                        | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("       |                                                                                                                                                    | \n");
        System.out.println("      |                                                                                                                                                      | \n");
        System.out.println("    |                                                                                                                                                          | \n");
        System.out.println("  |                                                                                                                                                              |  \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("  |                                                                                                                                                              | \n");
        System.out.println("   * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * *  \n");
        System.out.println("   * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * * * *  * * *  \n");
        System.out.println("   _______________________________________________________________________________________________________________________________________________________________  \n\n\n");



// *******************************************************************************************************************





        choix = s.nextInt();

        switch (choix){
            case 1 :

                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * *                                Gestion Du Parc De L'Agence                                        * * *|                          \n");
                System.out.println("  |                       |* *                        __________________________________________________                             * *|                          \n");
                System.out.println("  |                       |*                                                                                                           *|                          \n");
                System.out.println("  |                       |*                   1)  Ajout d'un Véhicule                                                                 *|                          \n");
                System.out.println("  |                       |*                   2)  Modification de l'etat d'un Véhicule                                                *|                          \n");
                System.out.println("  |                       |*                   3)  Suppression d'un Véhicule                                                           *|                          \n");
                System.out.println("  |                       |*                   4)  Consultation Parc                                                                   *|                          \n");
                System.out.println("  |                       |*                   5)  Liste des Véhicules loués                                                           *|                          \n");
                System.out.println("  |                       |*                   6)  Liste des Véhicules en cours de réparation                                          *|                          \n");
                System.out.println("  |                       |*                   7)  Liste des Véhicules disponibles                                                     *|                          \n");
                System.out.println("  |                       |*                   8)  Retour au menu principal                                                            *|                          \n");
                System.out.println("  |                       |* *                                                                                                       * *|                          \n");
                System.out.println("  |                       |* * *                                                                                                   * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");

                int choice1 =s.nextInt();
                switch (choice1){
                    case 1 :
                        parc.ajouterVehicule();

                        break;
                    case 2 :
                        System.out.println("Saisir la matricule de la véhicule que vous voulez modifier ");
                        int mat =s.nextInt();
                        System.out.println("Saisir la nouvelle etat ! ");
                        String etat=s.nextLine();
                        parc.modifierEtat(mat,etat);
                        break;
                    case 3 :
                        System.out.println("Saisir la matricule de la véhicule que vous voulez supprimer  ");
                        int matr =s.nextInt();
                        parc.supprimerVehicule(matr);
                        break;
                    case 4 :
                        parc.afficherVehicule();
                        break;
                    case 5 :
                        parc.afficherLoue();
                        break;
                    case 6 :
                        parc.afficherReparation();
                        break;
                    case 7 :
                        parc.afficherDisponible();
                        break;
                    case 8:

                        break;
                    default:
                        System.out.println("Saisir un choix valide SVP !");
                        break ;
                }




                break;
            case 2 :
                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * *                                      Gestion Locations                                            * * *|                          \n");
                System.out.println("  |                       |* *                        __________________________________________________                             * *|                          \n");
                System.out.println("  |                       |*                                                                                                           *|                          \n");
                System.out.println("  |                       |*                   1)  Nouvelle Location                                                                   *|                          \n");
                System.out.println("  |                       |*                   2)  Fin Location                                                                        *|                          \n");
                System.out.println("  |                       |*                   3)  Consultation des locations en cours                                                 *|                          \n");
                System.out.println("  |                       |*                   4)  Consultation des Véhicules loués par un client                                      *|                          \n");
                System.out.println("  |                       |*                   5)  Retour au menu principal                                                            *|                          \n");
                System.out.println("  |                       |* *                                                                                                       * *|                          \n");
                System.out.println("  |                       |* * *                                                                                                   * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");

                int choice2=s.nextInt();
                switch(choice2){
                    case 1 :
                        location.ajouterLoc(parc);
                        break;
                    case 2 :
                        System.out.println("Saisir la matricule du véhicule que vous voulez supprimer !");
                        int m =s.nextInt();
                        System.out.println("Saisir votre CIN !");
                        int cin=s.nextInt();
                        location.supprimerloc(m,cin,historique,parc);
                        break;
                    case 3 :
                        location.afficherLoc();
                        break;
                    case 4 :
                        System.out.println("Saisir le CIN du client ! ");
                        int ncin=s.nextInt();
                        historique.locationClient(ncin,parc);
                        break;
                    case 5 :
                        break;
                    default:
                        System.out.println("Saisir un choix valide SVP !");
                        break;
                }






                break;
            case 3 :
                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * *                                         Statistiques                                              * * *|                          \n");
                System.out.println("  |                       |* *                        __________________________________________________                             * *|                          \n");
                System.out.println("  |                       |*                                                                                                           *|                          \n");
                System.out.println("  |                       |*                   1)  Nombre de locations pour une période déterminée                                     *|                          \n");
                System.out.println("  |                       |*                   2)  Total des revenus pour une période déterminée                                       *|                          \n");
                System.out.println("  |                       |*                   3)  Liste des clients à risque                                                          *|                          \n");
                System.out.println("  |                       |*                   4)  Retour au menu principal                                                            *|                          \n");
                System.out.println("  |                       |* *                                                                                                       * *|                          \n");
                System.out.println("  |                       |* * *                                                                                                   * * *|                          \n");
                System.out.println("  |                       |* * * *                                                                                               * * * *|                          \n");
                System.out.println("  |                       |* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *|                          \n");
                System.out.println("     ______________________________________________________________________________________________________________________________________________________\n\n");

                int choice3=s.nextInt();
                choice3=s.nextInt();
                switch (choice3)
                {
                    case 1 :
                        historique.locationDate();
                        break;
                    case 2 :
                        historique.revenuDate();
                        break;
                    case 3 :
                        historique.clientArisque();
                        break;
                    case 4 :
                        break;
                    default:
                        System.out.println("Saisir un choix valide SVP !");
                        break;
                }




                break;
            case 4 :
                System.exit(0);
                break;
            default:
                System.out.println("Saisir un choix valide SVP !");
                break;


        }






















    }
}