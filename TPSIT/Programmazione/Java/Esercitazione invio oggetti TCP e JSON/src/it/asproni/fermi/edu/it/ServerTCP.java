package it.asproni.fermi.edu.it;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import com.google.gson.*;

public class ServerTCP {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		ArrayList<String> opzioni1 = new ArrayList<>();
		opzioni1.add("Milano");
		opzioni1.add("Roma");
		opzioni1.add("Napoli");
		opzioni1.add("Torino");
		Domanda d1 = new Domanda("Capitale d'Italia?", opzioni1, "Roma");

		ArrayList<String> opzioni2 = new ArrayList<>();
		opzioni2.add("7");
		opzioni2.add("10");
		opzioni2.add("12");
		opzioni2.add("14");
		Domanda d2 = new Domanda("Quanto fa 3 x 4?", opzioni2, "12");

		ArrayList<String> opzioni3 = new ArrayList<>();
		opzioni3.add("TCP");
		opzioni3.add("UDP");
		opzioni3.add("FTP");
		opzioni3.add("SMTP");
		Domanda d3 = new Domanda("Quale protocollo usa questo quiz?", opzioni3, "TCP");

		ArrayList<Domanda> listaDomande = new ArrayList<>();
		listaDomande.add(d1);
		listaDomande.add(d2);
		listaDomande.add(d3);
		Questionario questionario = new Questionario(listaDomande);

		ServerSocket server = new ServerSocket(50000);
		Socket socket = server.accept();
		ObjectOutputStream scrivi = new ObjectOutputStream(socket.getOutputStream());
		scrivi.flush();
		ObjectInputStream leggi = new ObjectInputStream(socket.getInputStream());

		Gson gson = new Gson();
		String json = gson.toJson(questionario);
		scrivi.writeObject(json);
		scrivi.flush();

		RisposteQuestionario risposte = (RisposteQuestionario) leggi.readObject();

		int punteggio = 0;
		for (int i = 0; i < listaDomande.size(); i++) {
			String corretta = listaDomande.get(i).getRispostaCorretta();
			String scelta = risposte.getRisposte().get(i).getRispostaScelta();
			if (corretta.equals(scelta)) {
				punteggio++;
			}
		}

		scrivi.writeObject(punteggio);
		scrivi.flush();

		leggi.close();
		scrivi.close();
		socket.close();
		server.close();
	}
}
