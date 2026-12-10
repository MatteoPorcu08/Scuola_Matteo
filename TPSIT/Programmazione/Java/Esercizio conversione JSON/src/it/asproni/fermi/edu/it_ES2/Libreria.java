package it.asproni.fermi.edu.it_ES2;

import java.util.ArrayList;

public class Libreria {
    private ArrayList<Libro> libri;
    private String indirizzo;
    private Persona proprietario;

    public Libreria(ArrayList<Libro> libri, String indirizzo, Persona proprietario) {
        this.libri = libri;
        this.indirizzo = indirizzo;
        this.proprietario = proprietario;
    }
}
