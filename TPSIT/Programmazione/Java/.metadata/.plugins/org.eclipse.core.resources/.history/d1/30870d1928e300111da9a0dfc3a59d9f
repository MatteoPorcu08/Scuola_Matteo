package fermi.asporni.socket.verifica_tpsit;

import java.net.*;
import java.io.*;

public class Server  {


	public static void main(String[] args) throws IOException{
		ServerSocket server = new ServerSocket (51231);
		System.out.println("Server avviato...");
		
		while (true) {
		Socket socket = server.accept();
		
		
		
		DataOutputStream scrivi = new DataOutputStream (socket.getOutputStream());
		DataInputStream leggi = new DataInputStream (socket.getInputStream());
		
		String richiesta = "1-Calcolo Area Cechio "
				         + "\n2-Calcolo Area Triangolo"
				         + "\n3-Calcolo Area Quadrato "
				         + "\n4-Exit";
		
		int scelta = 0;
		
		do {
		
		scrivi.writeUTF(richiesta);
		
		scelta = leggi.readInt();
		System.out.println("Scelta dell'utente: " +scelta);
		
		switch(scelta) {
		
		case 1:
			String cerchio = "Dammi la misura del raggio";
			scrivi.writeUTF(cerchio);
			
			double raggio = leggi.readDouble();
			System.out.println("Raggio" +raggio);
			
			double areaCerchio = raggio*raggio*Math.PI;
			
			scrivi.writeDouble(areaCerchio);
			break;
			
		case 2:
			String rettangolo = "Dammi la misura di base e altezza";
			scrivi.writeUTF(rettangolo);
			
			double base = leggi.readDouble();
			double altezza = leggi.readDouble();
			System.out.println("Base" +base+ "Altezza" +altezza);
			
			double areaRettangolo = base*altezza;
			
			scrivi.writeDouble(areaRettangolo);
			break;
			
		case 3:
			String quadrato = "Dammi la misura del lato";
			scrivi.writeUTF(quadrato);
			
			double lato = leggi.readDouble();
			System.out.println("Lato" +lato);
			
			double areaQuadrato = lato*lato;
			
			scrivi.writeDouble(areaQuadrato);
			break;
			
		case 4:
			String exit = "Arrivederci";
			scrivi.writeUTF(exit);
			break;
			
		default:
			scrivi.writeUTF("Errore, scelta non disponibile");
			break;
		}
		
		} while (scelta != 4);
		
		leggi.close();
		scrivi.close();
		socket.close();
		}
	}
}