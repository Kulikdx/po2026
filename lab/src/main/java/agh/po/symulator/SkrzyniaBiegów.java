package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent {
    int aktualnyBieg;
    int ilośćBiegów;

    Sprzęgło sprzęgło;

    public SkrzyniaBiegów(String nazwa, int waga, int cena, int ilośćBiegów, Sprzęgło sprzęgło){
        super(nazwa, waga, cena);
        this.ilośćBiegów = ilośćBiegów;
        this.sprzęgło = sprzęgło;
    }

    public void zwiększBieg() throws Exception {
        if (sprzęgło.stanSprzęgła == false){
            throw new Exception("Nie mozna zmienic biegu bez sprzegla");
        }
        if (aktualnyBieg < ilośćBiegów){
            aktualnyBieg = aktualnyBieg + 1;
        }
    }

    public void zmniejszBieg() throws Exception {
        if (sprzęgło.stanSprzęgła == false){
            throw new Exception("Nie mozna zmienic biegu bez sprzegla");
        }
        if (aktualnyBieg > 0){
            aktualnyBieg = aktualnyBieg - 1;
        }
    }

    public int getBieg(){
        return aktualnyBieg;
    }
}