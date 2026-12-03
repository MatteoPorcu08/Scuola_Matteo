package fermi.asproni.it;

import java.io.Serializable;

public class Indovina implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7305519284016627745L;
	private int tentativo;
	private String risultato;

	
	public Indovina(int tentativo, String risultato) {
		this.tentativo = tentativo;
		this.risultato = risultato;
	}
	
	public int getTentativo() {
		return tentativo;
	}
	
	public void setTentativo(int tentativo) {
		this.tentativo = tentativo;
	}
	
	public String getRisultato() {
		return risultato;
	}
	
	public void setRisultato(String risultato) {
		this.risultato = risultato;
	}
}