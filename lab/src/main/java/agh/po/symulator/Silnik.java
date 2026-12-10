package agh.po.symulator;

public class Silnik extends Komponent {
    int maxObroty;
    int obroty;

    public Silnik(String nazwa, int waga, int cena, int maxObroty){
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
    }

    public void uruchom(){
        obroty = 800;
    }

    public void zatrzymaj(){
        obroty = 0;
    }

    public void zwiększObroty(){
        if (obroty == 0) return;
        obroty = obroty + 100;
        if (obroty > maxObroty){
            obroty = maxObroty;
        }
    }

    public void zmniejszObroty(){
        if (obroty == 0) return;
        obroty = obroty - 100;
        if (obroty < 800){
            obroty = 800;
        }
    }

    public int getObroty(){
        return obroty;
    }
}