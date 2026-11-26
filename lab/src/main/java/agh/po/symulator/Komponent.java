package agh.po.symulator;

public class Komponent {
    String nazwa;
    int waga;
    int cena;

    public void Pozycja(String nazwa, int waga, int cena){
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
    }
    public String getNazwa() {
        return nazwa;
    }

    public double getWaga() {
        return waga;
    }

    public double getCena() {
        return cena;
    }
}
