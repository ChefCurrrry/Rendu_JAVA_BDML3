/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.Scanner;
/**
 *
 * @author starplatinum18
 */
public class Main {
    
    public static void main(String[] args){
        
        Client c1 = new Client(1, "Karim", "karim@example.com");
        Client c2 = new Client(2, "Léa", "lea@example.com");
        Client c3 = new Client(3, "Tom", "tom@example.com");
        Client c4 = new Client(4, "Inès", "ines@example.com");
        Client c5 = new Client(5, "Hugo", "hugo@example.com");
        
        // Magasin 1 : alimentation
        Produit p1  = new Produit(1,  "Pain", 2, 50);
        Produit p2  = new Produit(2,  "Lait", 1, 80);
        Produit p3  = new Produit(3,  "Fromage", 5, 30);
        Produit p4  = new Produit(4,  "Pommes", 3, 100);
        Produit p5  = new Produit(5,  "Riz", 2, 60);
        Produit p6  = new Produit(6,  "Pâtes", 1, 90);
        Produit p7  = new Produit(7,  "Chocolat", 4, 40);
        Produit p8  = new Produit(8,  "Café", 6, 25);

        // Magasin 2 : high-tech
        Produit p9  = new Produit(9,  "Clavier", 30, 15);
        Produit p10 = new Produit(10, "Souris", 20, 20);
        Produit p11 = new Produit(11, "Écran", 180, 8);
        Produit p12 = new Produit(12, "Casque", 60, 12);
        Produit p13 = new Produit(13, "Clé USB", 10, 50);
        Produit p14 = new Produit(14, "Webcam", 45, 10);
        Produit p15 = new Produit(15, "Enceinte", 70, 7);
        Produit p16 = new Produit(16, "Câble HDMI", 8, 40);

        // ===== Magasins =====
        Magasin magasin1 = new Magasin();

        // ===== Ajout des Produits =====
        magasin1.ajouterProduit(p1);
        magasin1.ajouterProduit(p2);
        magasin1.ajouterProduit(p3);
        magasin1.ajouterProduit(p4);
        magasin1.ajouterProduit(p5);
        magasin1.ajouterProduit(p6);
        magasin1.ajouterProduit(p7);
        magasin1.ajouterProduit(p8);
        magasin1.ajouterProduit(p9);
        magasin1.ajouterProduit(p10);
        magasin1.ajouterProduit(p11);
        magasin1.ajouterProduit(p12);
        magasin1.ajouterProduit(p13);
        magasin1.ajouterProduit(p14);
        magasin1.ajouterProduit(p15);
        magasin1.ajouterProduit(p16);
        
        
                Scanner sc = new Scanner(System.in);
        Panier panier = new Panier();
        int numeroCommande = 1;
        boolean continuer = true;

        while (continuer) {
            afficherMenu();
            System.out.print("Votre choix : ");

            while (!sc.hasNextInt()) {
                System.out.print("Veuillez entrer un nombre : ");
                sc.next();
            }
            System.out.println("");
            int num = sc.nextInt();
            sc.nextLine();

            switch (num) {

                case 1:
                    magasin1.afficherProduitsDisponibles();
                    break;

                case 2:
                    System.out.print("Nom du produit à ajouter : ");
                    String nom = sc.nextLine();
                    Produit p = magasin1.trouverProduitParNom(nom);

                    if (p != null) {
                        int dejaDansPanier = 0;
                        for (Produit prod : panier.getPanier()) {
                            if (prod == p) {
                                dejaDansPanier++;
                            }
                        }

                        if (dejaDansPanier < p.getQuantite()) {
                            panier.ajouterProduit(p);
                        } else {
                            System.out.println("Stock insuffisant pour " + p.getNom() + ".");
                        }
                    }
                    break;

                case 3:
                    if (panier.getPanier().isEmpty()) {
                        System.out.println("Votre panier est vide.");
                    } else {
                        panier.afficherPanier();
                        panier.calculerTotal();
                    }
                    break;

                case 4:
                    if (panier.getPanier().isEmpty()) {
                        System.out.println("Impossible de commander : votre panier est vide.");
                    } else {
                        Commande commande = new Commande(numeroCommande, c1, panier);
                        numeroCommande++;

                        for (Produit prod : panier.getPanier()) {
                            prod.setQuantite(prod.getQuantite() - 1);
                        }

                        commande.afficherDetail();
                        panier.getPanier().clear();
                    }
                    break;

                case 5:
                    System.out.println("Merci de votre visite, au revoir !");
                    continuer = false;
                    break;

                default:
                    System.out.println("Choix invalide, tapez un nombre entre 1 et 5.");
            }

            System.out.println();
        }

        sc.close();
    }

    public static void afficherMenu(){
        System.out.println(" --- Menu Magasin --- ");
        System.out.println("");
        System.out.println("1. Afficher les produits disponibles");
        System.out.println("");
        System.out.println("2. Ajouter un produit au panier");
        System.out.println("");
        System.out.println("3. Afficher le panier");
        System.out.println("");
        System.out.println("4. Passer la commande");
        System.out.println("");
        System.out.println("5. Quitter");
    }
}
