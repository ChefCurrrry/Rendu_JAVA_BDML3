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
public class Panier {
    private ArrayList<Produit> listProduit;
    
    public ArrayList<Produit> getPanier(){
        return listProduit;
    }
    public Panier(){
        listProduit = new ArrayList<>();
    }
    
    public void ajouterProduit(Produit p){
        listProduit.add(p);
        System.out.println("Produit ajouté dans le panier.");
    }
    public void supprimerProduit(Produit p){
        if (listProduit.contains(p)) {
            listProduit.remove(p);
            System.out.println(p.getNom() + " retiré du panier.");
        } else {
            System.out.println("Ce produit n'existe pas dans le panier.");
        }
    }
    public void afficherPanier(){
        System.out.println("Vous avez les Produits suivants dans votre panier : ");
        System.out.println("");
        for(Produit produit : listProduit){
            produit.afficherDetails();
        }
    }
    
    public void calculerTotal(){
        int total = 0;
        for(Produit p : listProduit){
            total += p.getPrix();
        }
        System.out.println("Le prix total du panier s'élève à : " + total +"€");
    }
    
    
    
}
