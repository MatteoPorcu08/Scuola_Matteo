package it.asproni.fermi.edu.it;
import java.io.Serializable;
import java.util.ArrayList;

public class RisposteQuestionario implements Serializable {

	private static final long serialVersionUID = 1L;
	private ArrayList<Risposta> risposte;

	public RisposteQuestionario(ArrayList<Risposta> risposte) {
		this.risposte = risposte;
	}

	public ArrayList<Risposta> getRisposte() {
		return risposte;
	}
}
