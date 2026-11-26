package agh.po.symulator;

public class Pozycja {
    int x;
    int y;

    public Pozycja(int x, int y){
        this.x = x;
        this.y = y;
    }


    void akualizujPozycję(int deltaX, int deltaY){
        x = x + deltaX;
        y = y + deltaY;
    }


}
