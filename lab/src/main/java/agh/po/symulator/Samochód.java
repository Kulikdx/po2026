package agh.po.symulator; //jedżDo(Pozycja cel)

public class Samochód {
    boolean stanWłączenia;
    String nrRejest;
    String model;
    int prędkosć_max;

    Silnik silnik;
    SkrzyniaBiegów skrzynia;
    Sprzęgło sprzęgło;
    Pozycja pozycja = new Pozycja(0, 0);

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
        pozycja.przemiesc(0.1, getAktPrędkość(), cel);
    }
    public double getWaga(){
        return silnik.getWaga() + skrzynia.getWaga() + sprzęgło.getWaga();
    }
    public double getAktPrędkość(){
        double prędkość = 0.01 * silnik.obroty * skrzynia.aktualnyBieg;
        return prędkość;
    }
    public Pozycja getAktPozycja(){
        return pozycja;
    }

    public Samochód(String model, String nrRejest, Silnik silnik, SkrzyniaBiegów skrzynia, Sprzęgło sprzęgło){
        this.model = model;
        this.nrRejest = nrRejest;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzęgło = sprzęgło;
    }

    public static void main(String[] args){
        Sprzęgło sprzęgło = new Sprzęgło("Sachs", 5, 300);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", 40, 2000, 6, sprzęgło);
        Samochód auto = new Samochód("Fiat", "TK4327", new Silnik("1.2", 120, 5000, 2000), skrzynia, sprzęgło);
        auto.włącz();

        try {
            auto.sprzęgło.wciśnij();
            auto.skrzynia.zwiększBieg();
            auto.sprzęgło.zwolnij();
            auto.skrzynia.zwiększBieg(); // bez sprzegla, ma byc wyjatek
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("obroty: " + auto.silnik.obroty + " bieg: " + auto.skrzynia.aktualnyBieg);

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        while (p.x != cel.x || p.y != cel.y){
            p.przemiesc(0.1, 10, cel);
            System.out.println(p.getPozycja());
        }
    }
}