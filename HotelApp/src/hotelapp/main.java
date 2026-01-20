/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotelapp;

/**
 *
 * @author ai772
 */

import java.time.LocalDateTime;

public class main {
    public static void main(String[] args) {

        Hotel hotel = new Hotel("Hotel Prova", Pais.ESPANYA);
        Client c1 = new Client("12345678A", "Joan");
        Habitacio h1 = new Habitacio(101, 80);

        Estada e1 = new Estada(c1, h1);

        e1.ferCheckin(LocalDateTime.of(2026, 1, 20, 14, 0));
        e1.ferCheckout(LocalDateTime.of(2026, 1, 22, 13, 30));

        System.out.println(e1);
        System.out.println("Factura total: " + e1.calcularFactura(hotel.getPais()) + " €");
    }
}
