package it.asproni.fermi.edu.it;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) throws UnknownHostException, IOException {
		
		Socket socket = new Socket("localhost", 50200);
		
		Scanner scanner = new Scanner(System.in);
		
		// INIAZIALIZZA IL FLUSSO PER RICEVERE E LEGGERE I DATI INVIATI DAL SERVER TRAMITE IL SOCKET
		DataInputStream leggi = new DataInputStream(socket.getInputStream());
		
		// CREA UNO STREAM DI OUTPUT PER INVIARE DATI PRIMITIVI Java SUL SOCKET
		DataOutputStream scrivi = new DataOutputStream(socket.getOutputStream());
		
		String messaggio;
		int prezzo, quantita;
		int operazione;
		
		// CHIEDO DI INSERIRE IL NOME DEL PRODOTTO
		System.out.println("Inserire il nome del prodotto:");
		messaggio = scanner.nextLine();
		scrivi.writeUTF(messaggio);
		
		// CHIEDO DI INSERIRE IL PREZZO 
		System.out.println("Inserire il prezzo del prodotto:");
		prezzo = scanner.nextInt();
		scrivi.writeInt(prezzo);
		
		// CHIEDO DI INSERIRE LA QUANTITA
		System.out.println("Inserire la quantita del prodotto:");
		quantita = scanner.nextInt();
		scrivi.writeInt(quantita);
		
		// CHIEDO DI SCEGLIERE L'OPERAZIONE DA EFFETTUARE
		System.out.println("\nScegli l'operazione da effettuare:");
		System.out.println("1. Calcolo del costo totale");
		System.out.println("2. Applicazione dello sconto");
		System.out.println("3. Calcolo dell'IVA (22%)");
		System.out.println("4. Calcolo del prezzo medio");
		operazione = scanner.nextInt();
		
		// INVIO IL CODICE DELL'OPERAZIONE SCELTA AL SERVER
		scrivi.writeInt(operazione);
		
		// LEGGO IL RISULTATO INVIATO DAL SERVER
		double risultato = leggi.readDouble();
		
		System.out.println("Nome prodotto: " + messaggio);
		
		System.out.printf("Risultato ottenuto: %.2f €\n", risultato);
		
		// CHIUSURA DEI FLUSSI E DEL SOCKET
		leggi.close();
		scrivi.close();
		socket.close();
		scanner.close();
	}
}