package agh.po.symulator;

public class Sprzęgło extends Komponent {
    boolean stanSprzęgła;

    public Sprzęgło(String nazwa, int waga, int cena){
        super(nazwa, waga, cena);
    }

    void wciśnij(){
        stanSprzęgła = true;
    }

    void zwolnij(){
        stanSprzęgła = false;
    }
}