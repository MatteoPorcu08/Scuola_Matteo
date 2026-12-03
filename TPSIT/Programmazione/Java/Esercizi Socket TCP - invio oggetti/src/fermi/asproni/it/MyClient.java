package fermi.asproni.it;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class MyClient {
	public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {
		Socket socket = new Socket("localhost", 57000);
		
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());
		Scanner tastiera = new Scanner(System.in);
		
		boolean indovinato = false;
		
		while (!indovinato) {
			System.out.print("Inserisci un numero tra 1 e 100: ");
			int numero = tastiera.nextInt();
			
			Indovina indovina = new Indovina(0, "");
			indovina.setTentativo(numero);
			scrivi.writeObject(indovina);
			scrivi.flush();
			
			Indovina risposta = (Indovina) leggi.readObject();
			System.out.println("Il numero "+risposta.getTentativo()+" è "+risposta.getRisultato());
			
			if (risposta.getRisultato().equals("corretto")) {
				indovinato = true;
			}
		}
		System.out.println("Hai indovinato!");
		
		tastiera.close();
		leggi.close();
		scrivi.close();
		socket.close();
	}
}