package esercizio3dic;

import java.util.ArrayList; // importo la classe perché non rientra in java.lang

public class AttoriPreferiti {
	// dichiaro e inizializzo l'ArrayList di String
	public ArrayList<String> attori = new ArrayList<String>();

	// metodo che stampa l'ArrayList in forma di elenco
	public void stampaLista() {
		System.out.println("I miei attori preferiti:");
		for (int i = 0; i < attori.size(); i++) { // size() recupera la dimensione dell'ArrayList
			System.out.println("* " + attori.get(i));
		}
		System.out.println(); // riga vuota
	} // fine del metodo

} // fine della classe