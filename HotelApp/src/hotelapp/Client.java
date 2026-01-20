/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelapp;

/**
 *
 * @author ai772
 */
public class Client {
    private String nif;
    private String nom;

    public Client(String nif, String nom) {
        this.nif = nif;
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Client [NIF=" + nif + ", Nom=" + nom + "]";
    }
}
