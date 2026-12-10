package it.asproni.fermi.edu.it;
import java.util.ArrayList;

public class Domanda {
	private String testo;
	private ArrayList<String> opzioni;
	private String rispostaCorretta;

	public Domanda(String testo, ArrayList<String> opzioni, String rispostaCorretta) {
		this.testo = testo;
		this.opzioni = opzioni;
		this.rispostaCorretta = rispostaCorretta;
	}

	public String getTesto() {
		return testo;
	}

	public ArrayList<String> getOpzioni() {
		return opzioni;
	}

	public String getRispostaCorretta() {
		return rispostaCorretta;
	}
}
