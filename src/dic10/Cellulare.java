package dic10;

import java.util.Scanner;

public class Cellulare {
	Scanner input = new Scanner(System.in);
	private double creditoDisponibile;private double tariffa; 
	private int chiamateEffettuate;
	
	public void gestisciMenu(){ // metodo dove si possono gestire le varie opzioni del menu
		
		
		int opzione = input.nextInt();
		switch(opzione) {
			case 1: 
				System.out.println("1) Ricarica");
				System.out.println("Secgli queste opzioni di importo: " + 5 + " euro, " + 10 + " euro oppure " + 25 + " euro" );
					int scelta = input.nextInt();
						if (scelta == 5){
							creditoDisponibile = creditoDisponibile + 5; // il credito disponibile è ora a 5 euro
							System.out.println("Hai effettuato una ricarica di: " + 5 + " euro");
						}else if (scelta == 10){
							creditoDisponibile = creditoDisponibile + 10; // il credito disponibile è ora a 10 euro
							System.out.println("Hai effettuato una ricarica di: " + 10 + " euro");
						}else if(scelta == 25) {
							creditoDisponibile = creditoDisponibile + 25; // il credito disponibile è ora a 25 euro
							System.out.println("Hai effettuato una ricarica di: " + 25 + " euro");
						}else {
							System.out.println("Importo inserito non valido!");
						}
				break;
			case 2:
				System.out.println("2) Imposta tariffa");
					System.out.println("Scegli il tuo piano tariffario");
					int soldi = input.nextInt(); // se l'utente scrive quindici...
						tariffa = soldi/100.0; //... nella variabile tariffa verrà salvato come 0.15 
					
				break;
			case 3:
				System.out.println("3) Chiama");
					int numeroDiTelefono = input.nextInt();
					System.out.println("Per quanti minuti vuoi effettuare la chaiamta?");
					int minuti =input.nextInt();
					double costoChiamata = tariffa*minuti;
						if(costoChiamata>creditoDisponibile) {
							System.out.println("Credito insufficente per effettuare la chiamata!");
						}else {
							creditoDisponibile = creditoDisponibile - costoChiamata; 
							chiamateEffettuate = chiamateEffettuate + 1;
							System.out.println("Chiamata in corso...");
						}
						
				break;
			case 4:
				System.out.println("4) Credito");
				System.out.println("Credito attuale: " +  creditoDisponibile + " euro");
				break;
			case 5:
				System.out.println("5) Contatore chiamate");
				System.out.println("Chiamate effettuate: "+ chiamateEffettuate);
				break;
			case 6:
				System.out.println("6) Azzera chiamate");
				break;
			case 7:
				System.out.println("7) Spegni");
				break;
		}
				
	}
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
