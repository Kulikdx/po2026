package agh.po.symulator;

public class Silnik {
    int maxObroty;
    int obroty;

    public Silnik(int maxObroty){
        this.maxObroty = maxObroty;
    }

    public void uruchom(){
        obroty = 800;
    }

    public void zatrzymaj(){
        obroty = 0;
    }

    public void zwiększObroty(){
        obroty = obroty + 500;
    }

    public void zmiejszObroty(){
        obroty = obroty - 500;
    }
}
