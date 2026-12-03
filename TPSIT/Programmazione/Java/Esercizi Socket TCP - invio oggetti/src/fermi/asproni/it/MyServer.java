package fermi.asproni.it;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		int numeroCasuale = new java.util.Random().nextInt(100) + 1;
		System.out.println("Numero da indovinare: "+numeroCasuale);
		
		ServerSocket server = new ServerSocket(57000);
		Socket socket = server.accept();
		
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());
		
		boolean indovinato = false;
		
		while (!indovinato) {
			Indovina indovina = (Indovina) leggi.readObject();
			int tentativo = indovina.getTentativo();
			System.out.println("Tentativo ricevuto: "+tentativo);
			
			Indovina risposta = new Indovina(tentativo, "");
			if (tentativo > numeroCasuale) {
				risposta.setRisultato("troppo alto");
			} else if (tentativo < numeroCasuale) {
				risposta.setRisultato("troppo basso");
			} else {
				risposta.setRisultato("corretto");
				indovinato = true;
			}
			
			scrivi.writeObject(risposta);
			scrivi.flush();
		}
		
		leggi.close();
		scrivi.close();
		socket.close();
		server.close();
	}
}