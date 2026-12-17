package agh.po.symulator;

public class Sprzęgło extends Komponent {
    boolean stanSprzęgła;

    public Sprzęgło(String nazwa, int waga, int cena){
        super(nazwa, waga, cena);
    }

    public void wciśnij(){
        stanSprzęgła = true;
    }

    public void zwolnij(){
        stanSprzęgła = false;
    }

    public boolean isWciśnięte(){
        return stanSprzęgła;
    }
}