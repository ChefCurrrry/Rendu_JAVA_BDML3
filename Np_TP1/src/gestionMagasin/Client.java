/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

/**
 *
 * @author starplatinum18
 */
public class Client {
    
    private int id;
    private String nom, email;
    
    public Client(int identifiant, String name, String mail){
        this.id = identifiant;
        this.nom = name;
        this.email = mail;
    }
    
    public int getId(){
        return id;
    }
    public String getNom(){
        return nom;
    }
    public String getEmail(){
        return email;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setNom(String nom){
        this.nom = nom;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void afficherDetails(){
        System.out.println("Détails du Client : ");
        System.out.println("Identifiant : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Email : " + email);
        System.out.println("");
    }
}
