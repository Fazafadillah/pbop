package P9;

public class No2 {
    protected double alas, tinggi;

    public No2(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitung(){
        return (alas*tinggi)/2;
    }

    public double getLuas(){
        return hitung();
    }
}
