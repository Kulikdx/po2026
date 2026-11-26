package agh.po.symulator; //jedżDo(Pozycja cel)

public class Samochód {
    boolean stanWłączenia;
    String nrRejest;
    String model;
    int prędkosć_max;

    Silnik silnik;
    SkrzyniaBiegów skrzynia;
    Sprzęgło sprzęgło;

    public void włącz(){
        silnik.uruchom();
        stanWłączenia = true;
    }
    public void wyłącz(){
        silnik.zatrzymaj();
        stanWłączenia = false;
        skrzynia.aktualnyBieg = 0;
    }
    public void jedźDo(Pozycja cel){

    }
    public void getWaga(){

    }
    public void getAktPrędkość(){
        int prędkość = 2 * silnik.obroty * skrzynia.aktualnyBieg;

    }
    public void getAktPozycja(){

    }

    public Samochód(String nrRejest, Silnik silnik, SkrzyniaBiegów skrzynia, Sprzęgło sprzęgło){
        this.nrRejest = nrRejest;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzęgło = sprzęgło;
    }

    public static void main(String[] args){
        Samochód auto = new Samochód("TK4327", new Silnik(2000), new SkrzyniaBiegów(6),new Sprzęgło());
        auto.włącz();
        auto.sprzęgło.wciśnij();
        auto.skrzynia.zwiększBieg();

    }
}
