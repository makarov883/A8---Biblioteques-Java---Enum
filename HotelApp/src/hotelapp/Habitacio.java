/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelapp;

public class Habitacio {
    private int numero;
    private double preuNit;

    public Habitacio(int numero, double preuNit) {
        this.numero = numero;
        this.preuNit = preuNit;
    }

    public int getNumero() {
        return numero;
    }

    public double getPreuNit() {
        return preuNit;
    }

    @Override
    public String toString() {
        return "Habitació " + numero + " - " + preuNit + "€/nit";
    }
}
