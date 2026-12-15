package dic10;

import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		  Cellulare mioTelefono = new Cellulare();
		  Scanner input = new Scanner(System.in);
			while (true) {
				  mioTelefono.stampaMenu();
			  int opzione = input.nextInt();
				  switch (opzione) {
				  case 1:
					  mioTelefono.ricarica();
					  break;
				  case 2:
					  mioTelefono.impostaTariffa();
					  break;
				  case 3:
					  mioTelefono.chiama();
					  break;
				  case 4: 
					  mioTelefono.visualizzaCredito();
					  break;
				  case 5:
					  mioTelefono.visualizzaChiamate();
					  break;
				  case 6:
					  mioTelefono.azzeraChiamate();
					  break;
				  case 7:
					  mioTelefono.spegni();
					  System.exit(0);
					  input.close();
					  break;
					  
				  } // fine switch
			  }
		}		  
  }// fine metodo



