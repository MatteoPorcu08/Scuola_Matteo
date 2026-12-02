package fermi.asproni.it;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
	public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {
		Socket socket = new Socket("localhost", 50000);
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());
		
		Prodotto prod = new Prodotto("Laptop", 100.0);
		scrivi.writeObject(prod);
		scrivi.flush();
		
		Prodotto risposta = (Prodotto) leggi.readObject();
		System.out.println("Prezzo con IVA di "+risposta.getNome()+": "+risposta.getPrezzo());
		
		leggi.close();
		scrivi.close();
		socket.close();
	}
}