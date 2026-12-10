package it.asproni.fermi.edu.it_ES1;

import com.google.gson.*;

public class LabJSON {

	public static void main(String[] args) {
		
		Gson gson = new Gson();
		
		String json = "{\"nome\":\"LAB M1\",\"agibile\":true,\"numPostazioni\":15,\"classiAttive\":[\"1A\",\"3B\",\"2B\"],\"dispositivi\":[{\"nome\":\"PC\",\"descrizione\":\"postazione\",\"quantita\":20},{\"nome\":\"Print\",\"descrizione\":\"stampante\",\"quantita\":1}]}\r\n"
				+ "";
		
		Laboratorio lab = gson.fromJson(json, Laboratorio.class);
		
		System.out.println(lab.getNome()+"\n"+ lab.getNumPostazioni());
		
	}
}