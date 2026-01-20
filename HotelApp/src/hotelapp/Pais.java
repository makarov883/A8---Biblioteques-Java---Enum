/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package hotelapp;

/**
 *
 * @author ai772
 */
public enum Pais {
    ANDORRA(0),
    ESPANYA(16),
    FRANÇA(8),
    PORTUGAL(12);

    private double iva;

    Pais(double iva) {
        this.iva = iva;
    }

    public double getIva() {
        return iva;
    }
}
