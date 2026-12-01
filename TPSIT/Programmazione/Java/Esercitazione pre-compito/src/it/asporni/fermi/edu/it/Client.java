package it.asporni.fermi.edu.it;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws UnknownHostException, IOException {
        
        Socket socket = new Socket("localhost", 50400);
        Scanner scanner = new Scanner(System.in);
        
        DataInputStream leggi = new DataInputStream(socket.getInputStream());
        DataOutputStream scrivi = new DataOutputStream(socket.getOutputStream());
        
        double saldoIniziale = leggi.readDouble();
        System.out.println("Connesso. Saldo iniziale: " + saldoIniziale + " €");
        
        int scelta;
        
        do {
            System.out.println("\nScegli l'operazione da effettuare:");
            System.out.println("1. Deposito");
            System.out.println("2. Prelievo");
            System.out.println("3. Calcolo degli interessi");
            System.out.println("4. Verifica del saldo");
            System.out.println("5. Esci");
            System.out.print("Scelta: ");
            scelta = scanner.nextInt();
            
            scrivi.writeInt(scelta);
            
            switch (scelta) {
                case 1: 
                    System.out.print("Inserisci l'importo da depositare: ");
                    double deposito = scanner.nextDouble();
                    scrivi.writeDouble(deposito);
                    
                    double nuovoSaldoDep = leggi.readDouble();
                    System.out.println("Deposito eseguito. Nuovo saldo: " + nuovoSaldoDep + " €");
                    break;
                    
                case 2: 
                    System.out.print("Inserisci l'importo da prelevare: ");
                    double prelievo = scanner.nextDouble();
                    scrivi.writeDouble(prelievo);
                    
                    boolean esito = leggi.readBoolean();
                    if (esito) {
                        double nuovoSaldoPrel = leggi.readDouble();
                        System.out.println("Prelievo eseguito. Nuovo saldo: " + nuovoSaldoPrel + " €");
                    } else {
                        System.out.println("Errore: saldo insufficiente!");
                    }
                    break;
                    
                case 3: 
                    double interessi = leggi.readDouble();
                    System.out.println("Interessi calcolati: " + interessi + " €");
                    break;
                    
                case 4: 
                    double saldoAttuale = leggi.readDouble();
                    System.out.println("Saldo attuale: " + saldoAttuale + " €");
                    break;
                    
                case 5:
                    System.out.println("Chiusura in corso...");
                    break;
                    
                default:
                    System.out.println("Opzione non valida.");
                    break;
            }
            
        } while (scelta != 5);
        
        socket.close();
        scanner.close();
        System.out.println("Client chiuso.");
    }
}