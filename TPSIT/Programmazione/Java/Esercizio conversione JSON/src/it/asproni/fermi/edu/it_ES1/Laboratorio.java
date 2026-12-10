package it.asproni.fermi.edu.it_ES1;

import java.util.ArrayList;

public class Laboratorio {
	
	String nome;
	private boolean agibile;
	private int numPostazioni;
	private ArrayList<String> classiAttive;
	private ArrayList<Dispositivo> dispositivi;
	
	
	public Laboratorio(String nome, boolean agibile, int numPostazioni, ArrayList<String> classiAttive,
			ArrayList<Dispositivo> dispositivi) {
		this.nome = nome;
		this.agibile = agibile;
		this.numPostazioni = numPostazioni;
		this.classiAttive = classiAttive;
		this.dispositivi = dispositivi;
	}
	
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public boolean isAgibile() {
		return agibile;
	}
	public void setAgibile(boolean agibile) {
		this.agibile = agibile;
	}
	public int getNumPostazioni() {
		return numPostazioni;
	}
	public void setNumPostazioni(int numPostazioni) {
		this.numPostazioni = numPostazioni;
	}
	public ArrayList<String> getClassiAttive() {
		return classiAttive;
	}
	public void setClassiAttive(ArrayList<String> classiAttive) {
		this.classiAttive = classiAttive;
	}
	public ArrayList<Dispositivo> getDispositivi() {
		return dispositivi;
	}
	public void setDispositivi(ArrayList<Dispositivo> dispositivi) {
		this.dispositivi = dispositivi;
	}
}