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
public class Magasin {
    
    
   private ArrayList<Produit> listeProduitDispo;
   
   public Magasin(){
       listeProduitDispo = new ArrayList<>();
   }
   public void ajouterProduit(Produit p){
        listeProduitDispo.add(p);
        System.out.println("Produit ajouté dans le catalogue.");
    }
   
   public void afficherProduitsDisponibles(){
       System.out.println("Liste des produits que notre magasin propose : ");
       for(Produit p : listeProduitDispo){
           System.out.println("Nom : " + p.getNom() + " ; Qauntite : " + p.getQuantite() + " ; " + "Prix : " +p.getPrix());
       }
   }
   
   public Produit trouverProduitParNom(String nom){
       boolean found = false;
       for(Produit p : listeProduitDispo){
           if(p.getNom().equals(nom)){
               found = true;
               System.out.println("Produit : " + nom + " trouvé");
               return p;
           }
       }
       if(!found)
           System.out.println("Produit : " + nom + "  n'a pas été trouvé");
       return null;
   }
}
