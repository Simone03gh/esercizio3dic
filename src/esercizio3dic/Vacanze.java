package esercizio3dic;

public class Vacanze {
	// campi dichiarati ma non inizializzati
	public int[] giorniVacanze; // array dei giorni di ferie (l'indice corrisponde agli anni di servizio)
	public int anniDiServizio; // anni di servizio del dipendente

	// metodo che inizializza e popola l'array
	public void setVacanze() {
		giorniVacanze = new int[7]; // istanzio l'array: indici da 0 a 6

		// popolo l'array in base alla tabella
		giorniVacanze[0] = 10; // meno di 1 anno
		giorniVacanze[1] = 15; // da 1 a 3 anni
		giorniVacanze[2] = 15;
		giorniVacanze[3] = 15;
		giorniVacanze[4] = 20; // da 4 a 5 anni
		giorniVacanze[5] = 20;
		giorniVacanze[6] = 25; // più di 5 anni
	} // fine del metodo

	// metodo che stampa i giorni di ferie spettanti
	public void mostraGiorniVacanze() {
		if (anniDiServizio < 0) {
			// gli anni negativi non esistono: messaggio di errore
			System.out.println("Errore: anni di servizio non validi (" + anniDiServizio + ")");
		} else if (anniDiServizio <= 5) {
			// gli anni di servizio fanno da indice dell'array
			System.out.println("Anni di servizio: " + anniDiServizio + " - Giorni di ferie: " + giorniVacanze[anniDiServizio]);
		} else {
			// oltre i 5 anni i giorni sono sempre gli stessi (ultimo elemento)
			System.out.println("Anni di servizio: " + anniDiServizio + " - Giorni di ferie: " + giorniVacanze[6]);
		}
	} // fine del metodo

} // fine della classe