package com.example.myapplication3;

public class Produkt {
    private String nazwaProduktu;
    private double cena;
    private boolean jestSkreslone;

    public Produkt(String nazwaProduktu, double cena) {
        this.nazwaProduktu = nazwaProduktu;
        this.cena = cena;
        jestSkreslone = false;
    }

    public String getNazwaProduktu() {
        return nazwaProduktu;
    }

    public void setNazwaProduktu(String nazwaProduktu) {
        this.nazwaProduktu = nazwaProduktu;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public boolean isJestSkreslone() {
        return jestSkreslone;
    }

    public void setJestSkreslone(boolean jestSkreslone) {
        this.jestSkreslone = jestSkreslone;
    }

    @Override
    public String toString() {
        return nazwaProduktu + ' ' + cena;
    }
}
