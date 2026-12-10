package it.asproni.fermi.edu.it;
import java.util.ArrayList;

public class Questionario {
	private ArrayList<Domanda> domande;

	public Questionario(ArrayList<Domanda> domande) {
		this.domande = domande;
	}

	public ArrayList<Domanda> getDomande() {
		return domande;
	}
}
