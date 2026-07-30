import entities.Customer;
import entities.Driver;
import entities.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

	private static final String[] NOMI = {
			"Giovanni", "Giacomo", "Marco", "Luca", "Andrea", "Francesca", "Chiara", "Sara",
			"Alessandro", "Matteo", "Elena", "Giulia", "Davide", "Simone", "Federica", "Martina",
			"Riccardo", "Paolo", "Valentina", "Silvia"
	};

	private static final String[] COGNOMI = {
			"Storti", "Poretti", "Rossi", "Bianchi", "Verdi", "Colombo", "Ferrari", "Romano",
			"Ricci", "Marino", "Greco", "Bruno", "Gallo", "Conti", "De Luca", "Costa",
			"Giordano", "Mancini", "Rizzo", "Lombardi"
	};

	private static final Random RANDOM = new Random();

	public static void main(String[] args) {
		// ************************************** ARRAY LIST ******************************************
		ArrayList<User> utenti = new ArrayList<>();
//
//		System.out.println("La lista è vuota? " + utenti.isEmpty());

		// Genero 100 utenti casuali, mescolando entities.Customer e entities.Driver
		for (int i = 0; i < 100; i++) {
			String nome = NOMI[RANDOM.nextInt(NOMI.length)];
			String cognome = COGNOMI[RANDOM.nextInt(COGNOMI.length)];
			String email = (nome + "." + cognome + i + "@example.com").toLowerCase();
			String password = "pass" + (10000 + RANDOM.nextInt(90000)); // sempre >= 8 caratteri
			int eta = RANDOM.nextInt(0, 99); // età tra 0 e 99

			if (RANDOM.nextBoolean()) {
				String creditCardNumber = String.valueOf(1000000000000000L + (long) (RANDOM.nextDouble() * 8999999999999999L));
				utenti.add(new Customer(nome, cognome, email, password, eta, creditCardNumber));
			} else {
				String licenseNumber = "LIC" + (100000 + RANDOM.nextInt(900000));
				utenti.add(new Driver(nome, cognome, email, password, eta, licenseNumber));
			}
		}

//		System.out.println(utenti);
//		System.out.println("Totale utenti generati: " + utenti.size()); // size() restituisce il numero di elementi contenuti nella lista
//
//		System.out.println("La lista è vuota? " + utenti.isEmpty()); // Torna true se la lista è vuota, false altrimenti
//
//		if (utenti.isEmpty()) System.out.println("La lista è vuota");
//		else System.out.println("La lista non è vuota");

		User primoUtente = utenti.get(0); // get restituisce un elemento in una specifica posizione della lista
		System.out.println(primoUtente);
		User secondoUtente = utenti.get(1);
//		System.out.println(secondoUtente);
//		System.out.println(utenti.getFirst()); // uguale a fare utenti.get(0);
//		System.out.println(utenti.getLast()); // uguale a fare utenti.get(99) oppure utenti.get(utenti.size() - 1);

		// set sostituisce/sovrascrive uno specifico elemento della lista
		utenti.set(0, new Customer("Aldo", "Baglio", "aldo@gmail.com", "123456789", 20, "1234567812345678"));

//		System.out.println(utenti);

		System.out.println("L'utente " + primoUtente + " è già nella lista?");
		System.out.println(utenti.contains(primoUtente)); // contains torna un booleano che mi dice se un certo elemento è presente nella lista o meno

		User ultimoUtente = utenti.getLast();

		utenti.remove(ultimoUtente); // Remove permette di rimuovere un elemento o specificando l'elemento preciso
		User utenteRimosso = utenti.remove(55); // oppure specificandone l'indice

		System.out.println("Totale utenti: " + utenti.size());


		ArrayList<Driver> drivers = new ArrayList<>();
		drivers.add(new Driver("Giacomo", "Poretti", "giacomo@gmail.com", "123456780", 20, "12j3oojs"));
		drivers.add(new Driver("Giovanni", "Storti", "giova@gmail.com", "123456780", 20, "zxcxzcxzcxz"));

		System.out.println(drivers);

		utenti.addAll(drivers); // A partire da un'altra lista/set/queue la prende e aggiunge tutti gli elementi alla lista utenti
		System.out.println("Totale utenti: " + utenti.size());

		utenti.removeAll(drivers);
		System.out.println("Totale utenti: " + utenti.size());

//		utenti.clear();
//		System.out.println("Totale utenti: " + utenti.size());

		// ************************************************ LAMBDA FUNCTIONS *****************************************
//
//		utenti.forEach(user -> {
//			System.out.println(user.getNomeCompleto());
//			System.out.println(user.getEmail());
//		});

		utenti.forEach(user -> System.out.println(user));
		// utenti.forEach(System.out::println); Sintassi equivalente alla riga precedente ma più compatta

		// utenti.removeIf(user -> user.eMaggiorenne()); // Rimuove tutti quelli che hanno l'età >=18

		System.out.println("Totale utenti: " + utenti.size());

		// ************************************************ STREAMS - OPERAZIONI INTERMEDIE *****************************************

//		Stream<User> stream = utenti.stream().filter(user -> user.getAge() >= 80 && user.getName().equals("Giacomo"));
//		// <-- FILTER NON TORNA UNA LISTA TORNA UNO STREAM
//		// Posso comunque stamparne il contenuto, basta fare un foreach
//		stream.forEach(user -> System.out.println(user));
//
//
//		Stream<String> stream1 = utenti.stream().map(user -> user.getEmail());
//		stream1.forEach(email -> System.out.println(email));
//
//
//		Stream<String> nomiMaggiorenni = utenti.stream()
//				.filter(user -> user.getAge() > 17)
//				.map(user -> user.getNomeCompleto())
//				.filter(nomeCompleto -> nomeCompleto.contains("Giacomo"));
//
//		nomiMaggiorenni.forEach(nomeCompleto -> System.out.println(nomeCompleto));


		// ************************************************ STREAMS - OPERAZIONI TERMINALI *****************************************

		boolean test = utenti.stream().anyMatch(user -> user.getAge() > 90); // Esiste almeno un utente con età > 90?
		System.out.println(test);

		boolean test2 = utenti.stream().allMatch(user -> user.getAge() > 90); // Sono tutti con più di 90 anni?
		System.out.println(test2);

		List<String> giacomiMaggiorenni = utenti.stream()
				.filter(user -> user.getAge() > 17)
				.map(user -> user.getNomeCompleto())
				.filter(nomeCompleto -> nomeCompleto.contains("Giacomo"))
				.toList(); // <- Il modo per ottenere a partire da uno stream, una vera e propria lista è usare il metodo terminale TO LIST!


		// ************************************************ DATE *****************************************
		LocalDate today = LocalDate.now();
		System.out.println(today);

		LocalDate tomorrow = today.plusDays(1);

		System.out.println(today.plusDays(1));
		System.out.println(today.plusYears(1));


		System.out.println(today.isAfter(tomorrow));
		System.out.println(tomorrow.isAfter(today));
		System.out.println(today.isBefore(tomorrow));

		LocalDate birthDay = LocalDate.of(1990, 1, 20);
		System.out.println(birthDay);
	}

}
