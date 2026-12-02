package fermi.asproni.it;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		ServerSocket server = new ServerSocket(50000);
		Socket socket = server.accept();
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());
		
		Prodotto prod = (Prodotto) leggi.readObject();
		System.out.println("Ricevuto: "+prod.getNome()+" - "+prod.getPrezzo());
		
		double prezzoIva = Math.round(prod.getPrezzo() * 1.22 * 100) / 100.0;
		Prodotto risposta = new Prodotto(prod.getNome(), prezzoIva);
		scrivi.writeObject(risposta);
		scrivi.flush();
		
		leggi.close();
		scrivi.close();
		socket.close();
		server.close();
	}
}