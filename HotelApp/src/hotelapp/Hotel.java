/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelapp;

/**
 *
 * @author ai772
 */
class Hotel {
    private String nom;
    private Pais pais;

    public Hotel(String nom, Pais pais) {
        this.nom = nom;
        this.pais = pais;
    }

    public Pais getPais() {
        return pais;
    }
    
}
