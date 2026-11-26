package agh.po.symulator;

public class SkrzyniaBiegów {
    int aktualnyBieg;
    int ilośćBiegów;

    Sprzęgło sprzęgło = new Sprzęgło();

    public SkrzyniaBiegów(int ilośćBiegów){
        this.ilośćBiegów = ilośćBiegów;
    }

    public void zwiększBieg(){
        if (aktualnyBieg<ilośćBiegów && sprzęgło.stanSprzęgła==true){
            aktualnyBieg = aktualnyBieg + 1;
        }
        else return;
    }

    public void zmniejszBieg(){
        if(aktualnyBieg>0 && sprzęgło.stanSprzęgła==true){
            aktualnyBieg = aktualnyBieg - 1;
        }
        else return;
    }
}
