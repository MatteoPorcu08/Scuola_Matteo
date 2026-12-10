package it.asproni.fermi.edu.it;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.*;

public class ClientTCP {
	public static void main(String[] args) throws UnknownHostException, IOException, ClassNotFoundException {
		Socket socket = new Socket("localhost", 50000);
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());
		Scanner tastiera = new Scanner(System.in);

		Gson gson = new Gson();
		String json = (String) leggi.readObject();
		Questionario questionario = gson.fromJson(json, Questionario.class);

		ArrayList<Risposta> listaRisposte = new ArrayList<>();

		for (int i = 0; i < questionario.getDomande().size(); i++) {
			Domanda domanda = questionario.getDomande().get(i);
			System.out.println(domanda.getTesto());
			System.out.println("1) " + domanda.getOpzioni().get(0));
			System.out.println("2) " + domanda.getOpzioni().get(1));
			System.out.println("3) " + domanda.getOpzioni().get(2));
			System.out.println("4) " + domanda.getOpzioni().get(3));

			int numero = 0;
			while (numero < 1 || numero > 4) {
				System.out.print("Scegli un numero tra 1 e 4: ");
				numero = tastiera.nextInt();
			}

			Risposta risposta = new Risposta(domanda.getTesto(), domanda.getOpzioni().get(numero - 1));
			listaRisposte.add(risposta);
		}

		RisposteQuestionario risposte = new RisposteQuestionario(listaRisposte);
		scrivi.writeObject(risposte);
		scrivi.flush();

		int punteggio = (int) leggi.readObject();
		System.out.println("Punteggio: " + punteggio);

		tastiera.close();
		leggi.close();
		scrivi.close();
		socket.close();
	}
}
