package it.asproni.fermi.edu.it;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
		public static void main(String[] args) throws IOException {
			
			ServerSocket serverSocket = new ServerSocket(50200);
			
			System.out.println("Server in esecuzione...");
			
			// METTO IL SERVER IN ATTESA DI RICEVERE UNA CONNESSIONE
			Socket socket = serverSocket.accept();
			System.out.println("Client connesso correttamente.");
			
			// INIAZIALIZZA IL FLUSSO PER RICEVERE E LEGGERE I DATI INVIATI DAL CLIENT TRAMITE IL SOCKET
			DataInputStream leggi = new DataInputStream (socket.getInputStream());
			
			// CREA UNO STREAM DI OUTPUT PER INVIARE DATI PRIMITIVI Java SUL SOCKET
			DataOutputStream scrivi = new DataOutputStream(socket.getOutputStream());
			
			// LEGGO I DATI INVIATI DAL CLIENT
			String nomeProdotto = leggi.readUTF();
			int prezzo = leggi.readInt();
			int quantita = leggi.readInt();
			int operazione = leggi.readInt();
			
			System.out.println("Ricevuto: " + nomeProdotto + " | Prezzo: " + prezzo + "€ | Qta: " + quantita + " | Opzione: " + operazione);
			
			// CALCOLO DEL COSTO TOTALE INIZIALE DI BASE
			double costoTotale = (double) prezzo * quantita;
			double risultato = 0.0;
			
			// ESEGUO L'OPERAZIONE RICHIESTA SULLA BASE DEL CODICE RICEVUTO
			switch (operazione) {
				case 1: 
					risultato = costoTotale;
					break;
				case 2: 
					 risultato = costoTotale - (costoTotale * 10 / 100);
					break;
				case 3: 
					risultato = costoTotale * 22/100;
					break;
				case 4: 
					risultato = costoTotale / quantita;
					break;
				default:
					System.out.println("Codice operazione errato ricevuto dal client.");
					break;
			}
			
			// INVIO IL RISULTATO CALCOLATO AL CLIENT
			scrivi.writeDouble(risultato);
			System.out.println("Risultato inviato: " + risultato + " €");
			
			// CHIUSURA DEI FLUSSI E DEI SOCKET
			scrivi.close();
			leggi.close();
			socket.close();
			serverSocket.close();
	}
}