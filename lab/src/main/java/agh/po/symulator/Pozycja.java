package agh.po.symulator;

public class Pozycja {
    double x;
    double y;

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }


    void aktualizujPozycję(double deltaX, double deltaY){
        x = x + deltaX;
        y = y + deltaY;
    }

    public void przemiesc(double dt, double v, Pozycja cel){
        double dx = cel.x - x;
        double dy = cel.y - y;
        double odległość = Math.sqrt(dx * dx + dy * dy);
        double krok = v * dt;

        if (odległość == 0 || krok >= odległość){
            x = cel.x;
            y = cel.y;
        }
        else {
            x = x + dx / odległość * krok;
            y = y + dy / odległość * krok;
        }
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public boolean rowna(Pozycja inna){
        return Math.abs(x - inna.x) < 0.01 && Math.abs(y - inna.y) < 0.01;
    }

    public String getPozycja(){
        return "(" + x + ", " + y + ")";
    }
}