/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.ArrayList;
/**
 *
 * @author starplatinum18
 */
public class Commande {
    
    private int idCommande;
    private Client client;
    private ArrayList<Produit> listeDeProduit;
    private int totalPanier;
    
    public Commande(int id, Client c,Panier p){
        idCommande = id;
        client = c;
        listeDeProduit = new ArrayList<>(p.getPanier());
        totalPanier = 0;
        for (Produit produit : listeDeProduit) {
            totalPanier += produit.getPrix();
        }
    }
    
    public void afficherDetail(){
        System.out.println("Détails de la commande : ");
        System.out.println("");
        System.out.println("Identifiant : " + idCommande);
        
        client.afficherDetails();
        
        System.out.println("Les produits de la commande : ");
        for(Produit produit : listeDeProduit){
            produit.afficherDetails();
        }
        
        System.out.println("Le prix total du panier s'élève à : " + totalPanier + "€");
        
    }
}
