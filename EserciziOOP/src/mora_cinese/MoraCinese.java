package mora_cinese;

import java.util.Scanner;

public class MoraCinese {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			while (true) {
				System.out.println("scegli sasso:0 carta:1 o forbici:2");
				int scelta = sc.nextInt();
				int scelta_pc = (int)(Math.random() * 3);
				String[] scelte =  {"sasso","carta","forbici"};
				
				String result = "giocatore: " + scelte[scelta] + "\n" + "pc: " + scelte[scelta_pc] + "\n";
				
				if (scelta == (scelta_pc - 1) || (scelta == 0 && scelta_pc == 2) || (scelta == 2 && scelta_pc == 0)) {
				    result += "VINCE IL PC";
				}
				else if (scelta == scelta_pc) {
					result += "PAREGGIO";
				} else {
					result += "VINCE IL GIOCATORE";
				}
				
				System.out.println(result + "\n" + "se fuoi giocare premi 1");
				if (sc.nextInt() != 1) {
					break;
				}
			}
			
		}

}
