package hotelapp;

import java.time.*;
import java.time.temporal.ChronoUnit;

public class Estada {
    private Client client;
    private Habitacio habitacio;
    private LocalDateTime entrada;
    private LocalDateTime sortida;
    private EstatEstada estat;

    public Estada(Client client, Habitacio habitacio) {
        this.client = client;
        this.habitacio = habitacio;
        this.estat = EstatEstada.CREADA;
    }

    public void ferCheckin(LocalDateTime entrada) {
        this.entrada = entrada;
        this.estat = EstatEstada.EN_CURS;
    }

    public void ferCheckout(LocalDateTime sortida) {
        this.sortida = sortida;
        this.estat = EstatEstada.CHECKOUT_FET;
    }

    public double calcularFactura(Pais pais) {
        long dies = ChronoUnit.DAYS.between(
                entrada.toLocalDate(),
                sortida.toLocalDate()
        );

        if (sortida.toLocalTime().isAfter(LocalTime.NOON)) {
            dies++;
        }

        double base = dies * habitacio.getPreuNit();
        double iva = base * pais.getIva() / 100;
        return base + iva;
    }

    private DiaSetmana obtenirDia() {
        return DiaSetmana.values()[entrada.getDayOfWeek().getValue() - 1];
    }

    @Override
    public String toString() {
        DiaSetmana dia = obtenirDia();
        return "Estada de " + client +
               "\nEntrada: " + entrada +
               "\nDia: " + dia + (dia.esLaborable() ? " (Laborable)" : " (Festiu)") +
               "\nEstat: " + estat;
    }
}
