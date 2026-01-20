/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package hotelapp;

/**
 *
 * @author ai772
 */
public enum DiaSetmana {
    DILLUNS(true),
    DIMARTS(true),
    DIMECRES(true),
    DIJOUS(true),
    DIVENDRES(true),
    DISSABTE(false),
    DIUMENGE(false);

    private boolean laborable;

    DiaSetmana(boolean laborable) {
        this.laborable = laborable;
    }

    public boolean esLaborable() {
        return laborable;
    }
}
    

