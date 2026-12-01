package fermi.asporni.socket.verifica_tpsit;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) throws IOException {
		Socket socket = new Socket("localhost", 51231);
		Scanner tastiera = new Scanner(System.in);

		DataOutputStream scrivi = new DataOutputStream(socket.getOutputStream());
		DataInputStream leggi = new DataInputStream(socket.getInputStream());

		int scelta;

		do {
			System.out.println(leggi.readUTF());
			System.out.print("Scelta: ");
			scelta = tastiera.nextInt();
			scrivi.writeInt(scelta);

			System.out.println(leggi.readUTF());

			switch (scelta) {

			case 1:
				double raggio;
				do {
					raggio = Double.parseDouble(tastiera.next().replace(",", "."));
					if (raggio <= 0) {
						System.out.println("Inserire un valore attendibile");
					}
				} while (raggio <= 0);
				scrivi.writeDouble(raggio);
				System.out.println("Area: " + leggi.readDouble());
				break;

			case 2:
				double base;
				do {
					System.out.print("Base: ");
					base = Double.parseDouble(tastiera.next().replace(",", "."));
					if (base <= 0) {
						System.out.println("Inserire un valore attendibile");
					}
				} while (base <= 0);

				double altezza;
				do {
					System.out.print("Altezza: ");
					altezza = Double.parseDouble(tastiera.next().replace(",", "."));
					if (altezza <= 0) {
						System.out.println("Inserire un valore attendibile");
					}
				} while (altezza <= 0);

				scrivi.writeDouble(base);
				scrivi.writeDouble(altezza);
				System.out.println("Area: " + leggi.readDouble());
				break;

			case 3:
				double lato;
				do {
					lato = Double.parseDouble(tastiera.next().replace(",", "."));
					if (lato <= 0) {
						System.out.println("Inserire un valore attendibile");
					}
				} while (lato <= 0);
				scrivi.writeDouble(lato);
				System.out.println("Area: " + leggi.readDouble());
				break;
			}

		} while (scelta != 4);

		leggi.close();
		scrivi.close();
		socket.close();
		tastiera.close();
	}
}