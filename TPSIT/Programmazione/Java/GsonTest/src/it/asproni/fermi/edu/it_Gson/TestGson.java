package it.asproni.fermi.edu.it_Gson;

import com.google.gson.*;

public class TestGson {
    public static void main(String[] args) {
        Persona persona = new Persona("Mario", 20, true);
        Gson gson = new Gson();
        
        String jsonPersona = gson.toJson(persona);
        
        System.out.println(jsonPersona);
        
        String datiJson = "{\"nome\":\"mario\",\"eta\":20,\"occupato\":true}";
        
        Persona persona2 = gson.fromJson(datiJson,Persona.class);
        System.out.println(persona2.getNome());
        
        }
    }