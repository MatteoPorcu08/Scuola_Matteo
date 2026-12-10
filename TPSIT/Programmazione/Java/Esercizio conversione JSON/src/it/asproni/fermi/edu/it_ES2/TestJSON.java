package it.asproni.fermi.edu.it_ES2;

import java.util.ArrayList;
import com.google.gson.*;

public class TestJSON {
    public static void main(String[] args) {
        Gson gson = new Gson();
        
        Persona persona = new Persona("Mario", "Rossi");
        Libro l1 = new Libro("La bella e la Bestia", 500);
        Libro l2 = new Libro("Daniele non parte", 1000);
        
        ArrayList<Libro> listaLibri = new ArrayList<>();
        listaLibri.add(l1);
        listaLibri.add(l2);
        
        Libreria libreria = new Libreria(listaLibri, "via Roma", persona);
        
        String libreriaJsonString = gson.toJson(libreria);
        System.out.println(libreriaJsonString);
    }
}
