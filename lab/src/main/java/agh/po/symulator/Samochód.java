package agh.po.symulator; //jedżDo(Pozycja cel)

import java.util.ArrayList;
import java.util.List;

public class Samochód extends Thread {
    boolean stanWłączenia;
    String nrRejest;
    String model;
    int prędkosć_max;

    Silnik silnik;
    SkrzyniaBiegów skrzynia;
    Sprzęgło sprzęgło;
    Pozycja pozycja = new Pozycja(0, 0);
    private volatile Pozycja cel;

    public void włącz(){
        silnik.uruchom();
        stanWłączenia = true;
        notifyListeners();
    }
    public void wyłącz(){
        silnik.zatrzymaj();
        stanWłączenia = false;
        skrzynia.aktualnyBieg = 0;
        notifyListeners();
    }
    public void jedźDo(Pozycja cel){
        this.cel = cel;
    }

    public void zwiększBieg() throws Exception {
        skrzynia.zwiększBieg();
        notifyListeners();
    }
    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }
    public void dodajGazu(){
        silnik.zwiększObroty();
        notifyListeners();
    }

    public void ujmijGazu(){
        silnik.zmniejszObroty();
        notifyListeners();
    }
    public void wciśnijSprzęgło(){
        sprzęgło.wciśnij();
        notifyListeners();
    }
    public void zwolnijSprzęgło(){
        sprzęgło.zwolnij();
        notifyListeners();
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(dt, getAktPrędkość(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }


    public double getWaga(){
        return silnik.getWaga() + skrzynia.getWaga() + sprzęgło.getWaga();
    }
    public double getAktPrędkość(){
        if (sprzęgło.stanSprzęgła == true) {
            return 0;
        }
        double prędkość = 0.01 * silnik.obroty * skrzynia.aktualnyBieg;
        return prędkość;
    }
    public Pozycja getAktPozycja(){
        return pozycja;
    }
    public String getModel(){
        return model;
    }
    public String getNrRejest(){
        return nrRejest;
    }
    public boolean isWłączony(){
        return stanWłączenia;
    }
    public Silnik getSilnik(){
        return silnik;
    }
    public SkrzyniaBiegów getSkrzynia(){
        return skrzynia;
    }
    public Sprzęgło getSprzęgło(){
        return sprzęgło;
    }

    @Override
    public String toString(){
        return model + " " + nrRejest;
    }

    public Samochód(String model, String nrRejest, Silnik silnik, SkrzyniaBiegów skrzynia, Sprzęgło sprzęgło){
        this.model = model;
        this.nrRejest = nrRejest;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.sprzęgło = sprzęgło;
        setDaemon(true);
        start();
    }

    public static void main(String[] args){
        Sprzęgło sprzęgło = new Sprzęgło("Sachs", 5, 300);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", 40, 2000, 6, sprzęgło);
        Silnik silnik = new Silnik("1.2", 120, 5000, 2000);
        Samochód auto = new Samochód("Fiat", "TK4327", silnik, skrzynia, sprzęgło);
        auto.włącz();

        try {
            auto.sprzęgło.wciśnij();
            auto.skrzynia.zwiększBieg();
            auto.sprzęgło.zwolnij();
            auto.skrzynia.zwiększBieg();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("obroty: " + auto.silnik.obroty + " bieg: " + auto.skrzynia.aktualnyBieg);

        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        while (p.x != cel.x || p.y != cel.y){
            p.przemiesc(0.1, 10, cel);
            System.out.println(p.getPozycja());

            auto.jedźDo(new Pozycja(100, 0));
            for (int i = 0; i < 20; i++) {
                System.out.println(auto.getAktPozycja().getPozycja());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
            }
        }
    }

    private final List<SamochodListener> listeners = new
            ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l)
    { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }
}