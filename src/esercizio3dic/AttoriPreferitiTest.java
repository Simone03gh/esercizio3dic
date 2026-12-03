package esercizio3dic;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti(); // creo l'istanza mieiAttori

		// popolo l'ArrayList
		mieiAttori.attori.add("Leonardo DiCaprio");
		mieiAttori.attori.add("Brad Pitt");
		mieiAttori.attori.add("Tom Hanks");
		mieiAttori.attori.add("Morgan Freeman");
		mieiAttori.attori.add("Robert De Niro");

		mieiAttori.stampaLista(); // prima stampa

		// rimuovo una voce e la reinserisco in una posizione differente
		mieiAttori.attori.remove("Tom Hanks"); // rimozione per valore
		mieiAttori.attori.add(0, "Tom Hanks"); // add(int index, E element): reinserisco in prima posizione

		mieiAttori.stampaLista(); // seconda stampa
	}

}