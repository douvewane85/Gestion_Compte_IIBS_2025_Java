package com.iibs;

import java.util.List;
import java.util.Scanner;
import com.iibs.core.factory.DatabaseFactory;
import com.iibs.core.factory.EntityType;
import com.iibs.core.factory.ServiceFactory;
import com.iibs.entity.Compte;
import com.iibs.entity.TypeCompte;
import com.iibs.services.CompteService;



public class Main {
    private static Scanner scanner=new Scanner(System.in);
    
    public static void main(String[] args) {
        /*
             Fabrique : Creation d'un famille d'instance 
                   -Database
                   -Repository 
                -Service
             
              Singleton  : on doit avoir une seule instance en memoire
                -Repository 
                -Service
         */
       
        CompteService compteService=(CompteService)ServiceFactory.createService(EntityType.Compte);
        do {
             System.out.println("1-Creer Compte");
             System.out.println("2-Lister les comptes");
             System.out.println("3-Quitter");
             System.out.println("Faites votre choix");
             int choix =scanner.nextInt();
             scanner.nextLine();
             switch (choix) {
                case 1:
                    creerCompte(compteService);
                    break;
             
                case 2:
                    afficherComptes(compteService);
                break;

                case 3:
                    DatabaseFactory.createDatabase().closeConnection();
                      return;
                default:
                    break;
             }
        } while (true);
        
    }


    private static void creerCompte(CompteService comptesService){
          var types= comptesService.getAllTypeCompte();
           for (var type : types) {
               System.out.println(type);
           }
           System.out.println("Entrer le Type");
           String typeChoisi =  scanner.nextLine();
           TypeCompte type = TypeCompte.valueOf(typeChoisi.toUpperCase());
           System.out.println("Entrer le Titulaire");
           String titulaire =  scanner.nextLine();
             Compte compte = new Compte();
             compte.setType(type);
             compte.setSolde(0);
             compte.setTitulaire(titulaire);
              comptesService.addCompte(compte);
            System.out.println("Compte créé avec succès !");
    }

    private static void afficherComptes(CompteService compteService) {

        List<Compte> comptes = compteService.getAllCompte();

        if (comptes.isEmpty()) {
            System.out.println("Aucun compte trouvé.");
            return;
        }

        System.out.println("\n--- LISTE DES COMPTES ---");
        for (Compte c : comptes) {
            System.out.println(
                "Numéro: " + c.getNumeroDeCompte() +
                " | Type: " + c.getType().name() +
                " | Solde: " + c.getSolde() + " FCFA"
            );
        }
    }

}