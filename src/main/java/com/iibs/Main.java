package com.iibs;

import java.util.List;
import java.util.Scanner;
import com.iibs.core.factory.DatabaseFactory;
import com.iibs.core.factory.EntityType;
import com.iibs.core.factory.ServiceFactory;
import com.iibs.entity.Compte;
import com.iibs.entity.Transaction;
import com.iibs.entity.TypeCompte;
import com.iibs.entity.TypeTransaction;
import com.iibs.services.CompteService;
import com.iibs.services.TransactionService;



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
        TransactionService transactionService=(TransactionService)ServiceFactory.createService(EntityType.Transaction);
        do {
             System.out.println("1-Creer Compte");
              System.out.println("2-Lister les comptes");
              System.out.println("4-Creer Transaction");
              System.out.println("5-Lister les Transaction d'un compte");
              System.out.println("3-Quitter");
              System.out.println("Faites votre choix");
             int choix =scanner.nextInt();
             scanner.nextLine();
             switch (choix) {
                case 1:
                    creerCompte(compteService);
                    break;
                case 4:
                    creerTransaction(transactionService);
                    break;
                case 5 : 
                  afficherTransactions(transactionService);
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

     private static void creerTransaction(TransactionService transactionService){

            System.out.println("Entrer le Numero du compte");
            String numeroCpte =  scanner.nextLine();
          var types= transactionService.getAllTypeTransactions();
           for (var type : types) {
               System.out.println(type);
           }
            System.out.println("Entrer le Type");
            String typeChoisi =  scanner.nextLine();
           TypeTransaction type = TypeTransaction.valueOf(typeChoisi.toUpperCase());
             System.out.println("Entrer le montant de la Transaction");
             double montant =  scanner.nextDouble();
             Transaction transaction = new Transaction();
             transaction.setType(type);
             transaction.setMontant(montant);
              transactionService.addTransaction(transaction,numeroCpte);
            System.out.println("Transaction créé avec succès !");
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

    private static void afficherTransactions(TransactionService transactionService) {

        System.out.println("Entrer le Numero du compte");
            String numeroCpte =  scanner.nextLine();
        var transactions = transactionService.getTransactionsByNumCompte(numeroCpte);

        if (transactions.isEmpty()) {
            System.out.println("Aucune Transaction  trouvé.");
            return;
        }

        System.out.println("\n--- LISTE DES TRANSACTIONS ---");
        for (Transaction t : transactions) {
            System.out.println(
                 "ID: " + t.getId() +
                " | Type: " + t.getType().name() +
                " | Montant: " + t.getMontant() + " FCFA"
            );
        }
    }

}