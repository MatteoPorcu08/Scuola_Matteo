package it.asproni.fermi.edu.it;
import java.io.Serializable;

public class Risposta implements Serializable {

	private static final long serialVersionUID = 1L;
	private String testoDomanda;
	private String rispostaScelta;

	public Risposta(String testoDomanda, String rispostaScelta) {
		this.testoDomanda = testoDomanda;
		this.rispostaScelta = rispostaScelta;
	}

	public String getTestoDomanda() {
		return testoDomanda;
	}

	public String getRispostaScelta() {
		return rispostaScelta;
	}
}
