package it.asporni.fermi.edu.it;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {
        
        ServerSocket serverSocket = new ServerSocket(50400);
        System.out.println("Server in esecuzione...");
        
        Socket socket = serverSocket.accept();
        System.out.println("Client connesso correttamente.");
        
        DataInputStream leggi = new DataInputStream(socket.getInputStream());
        DataOutputStream scrivi = new DataOutputStream(socket.getOutputStream());
        
        double saldo = 1500;
        
        scrivi.writeDouble(saldo);
        
        boolean attivo = true;
        
        while (attivo) {
            int scelta = leggi.readInt();
            
            switch (scelta) {
                case 1: 
                    double deposito = leggi.readDouble();
                    saldo = saldo + deposito;
                    scrivi.writeDouble(saldo);
                    break;
                    
                case 2: 
                    double prelievo = leggi.readDouble();
                    if (saldo >= prelievo) {
                        saldo = saldo - prelievo;
                        scrivi.writeBoolean(true);
                        scrivi.writeDouble(saldo);
                    } else {
                        scrivi.writeBoolean(false);
                    }
                    break;
                    
                case 3: 
                    double interessi = saldo * 0.02;
                    scrivi.writeDouble(interessi);
                    break;
                    
                case 4: 
                    scrivi.writeDouble(saldo);
                    break;
                    
                case 5: 
                    attivo = false;
                    break;
            }
        }
        
        socket.close();
        serverSocket.close();
        System.out.println("Server chiuso.");
    }
}