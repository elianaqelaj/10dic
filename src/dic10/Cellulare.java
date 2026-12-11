package dic10;

import java.util.Scanner;

public class Cellulare {
	Scanner input = new Scanner(System.in);
	private double creditoDisponibile;private double tariffa; 
	private int chiamateEffettuate;

		
		public void ricarica() { // inizio metodo ricarica()
				System.out.println("1) Ricarica");
				System.out.println("Secgli queste opzioni di importo: €5, €10 o €25 " );
					int scelta = input.nextInt();
						if (scelta == 5){
							creditoDisponibile = creditoDisponibile + 5; // il credito disponibile è ora a 5 euro
							System.out.println("Hai effettuato una ricarica di € 5");
						}else if (scelta == 10){
							creditoDisponibile = creditoDisponibile + 10; // il credito disponibile è ora a 10 euro
							System.out.println("Hai effettuato una ricarica di €10");
						}else if(scelta == 25) {
							creditoDisponibile = creditoDisponibile + 25; // il credito disponibile è ora a 25 euro
							System.out.println("Hai effettuato una ricarica di €25");
						}else {
							System.out.println("Importo inserito non valido!");
						}
		}// fine metodo ricarica()
		
			public void impostaTariffa() { // inizio metodo impostaTariffa()
				System.out.println("2) Imposta tariffa");
					System.out.println("Scegli il tuo piano tariffario in centesimi/minuto"); // specfico come l'utente deve impostare un piano tariffario
					int soldi = input.nextInt(); // se l'utente scrive quindici...
						tariffa = soldi/100.0; //... nella variabile tariffa verrà salvato come 0.15 
							if(tariffa < 0) { // la tariffa non può essere un numero negativo
								System.out.println("tariffa inserita non valida!");
								tariffa = 0.0; // annulla un valore negativo inseristo
							}else {
								System.out.println("La tua tariffa di  €" + tariffa + " al minuto è stata attivata");
							}
					
			}// fine metodo impostaTariffa()
			
			public void chiama() { // inizio metodo chiamata()
				System.out.println("3) Chiama");
					 if(creditoDisponibile <= 0 || tariffa <= 0){ // controllo se il credito è a zero prima di far provare l'utente a effettuare la chiamata
						System.out.println("Credito esaurito per effettuare la chiamata!/ tariffa inesistente!");
						return;	
					 }
					System.out.println("Digita il numero da comporre: ");
					String numeroDiTelefono = input.next(); 
					System.out.println("Per quanti minuti vuoi effettuare la chaiamata?");
					int minuti = input.nextInt();
						if(minuti < 0) {
							System.out.println("Dato inserito non valido!");
						}
						else {
							System.out.println("La chiamata in corso verso il numero " + numeroDiTelefono + " per " + minuti + " minuti.");

							double costoChiamata = tariffa*minuti; 
							// gestione del credito: la chiamata verrà effettuata ma il credito andrà a zero
								if(costoChiamata > creditoDisponibile) {
									System.out.println("Attenzione! il costo totale (" + costoChiamata + " €) supera il tuo credito residuo.");
									System.out.println("La chiamata verrà effettuata ma si interromperà prima del previsto.");
									creditoDisponibile = 0;
									chiamateEffettuate = chiamateEffettuate + 1;
								} else { // il credito è sufficiente per effettuare la chiamata
									 creditoDisponibile = creditoDisponibile - costoChiamata; 
							            chiamateEffettuate = chiamateEffettuate + 1;
							            
							            System.out.println("Chiamata in corso...");
							            System.out.println("Chiamata conclusa con successo.");
							            System.out.println("Costo dell'operazione: " + costoChiamata + "€");
									
								}
						}
			}// fine metodo chiamata()
			
			public void visualizzaCredito() { // inizio metodo visualizzaCredito()
				System.out.println("4) Credito");
				System.out.println("Credito attuale: " +  creditoDisponibile + " euro");
			}//fine metodo visualizzaCredito()
			
			public void visualizzaChiamate() {// inizio metodo visualizzaChiamate()
				System.out.println("5) Contatore chiamate");
				System.out.println("Chiamate effettuate: "+ chiamateEffettuate);
			}// fine metodo visualizzaChiamate()
			
			public void azzeraChiamate() { // inizio metodo azzeraChiamate()
				System.out.println("6) Azzera chiamate");
				chiamateEffettuate = 0;
				System.out.println ("Le chiamate sono state azzerate con successo.");
				System.out.println ("Chiamate effettuate: " + chiamateEffettuate);
			}// fine metodo azzeraChiamate()
			
			public void spegni() { // inizio metodo spegni
				System.out.println("7) Spegni");
				System.out.println("Spegnimento del cellulare...");
				System.out.println("Arrivederci alla prossima :)");
			}// fine metodo spegni
	
	
	
	//metodo per stampare il menu
			public void stampaMenu() {
				System.out.println("=== MENÙ ===");
			    System.out.println("1) Ricarica");
			    System.out.println("2) Imposta tariffa");
			    System.out.println("3) Chiama");
			    System.out.println("4) Visualizza Credito");
			    System.out.println("5) Contatore chiamate");
			    System.out.println("6) Azzera contatore");
			    System.out.println("7) Spegni");
			    System.out.print("Scegli un'opzione: ");
			}
			
	
}
