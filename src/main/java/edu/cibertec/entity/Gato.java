package edu.cibertec.entity;

public class Gato implements Animal {
    @Override public void comer() { System.out.println("El gato está comiendo."); }
    @Override public String emitirSonido() {
        String s = "¡Miau!";
        System.out.println(s);
        return s;
    }
}