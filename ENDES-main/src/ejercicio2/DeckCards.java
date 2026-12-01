package ejercicio2;

import java.util.ArrayList;

public class DeckCards {

	public static void main(String[] args) {

		// Palos y valores posibles de la baraja
		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };

		// Lista donde iremos metiendo todas las cartas
		ArrayList<Card> deck = new ArrayList<Card>();

		// Recorre cada palo y cada valor para crear las 52 cartas y añadirlas a la lista
		for (int i = 0; i < suits.length; i++) {
			for (int j = 0; j < values.length; j++) {
				Card card = new Card(suits[i], values[j]);
				deck.add(card);
			}
		}

		// Mezcla la baraja cambiando la carta de la posición i por otra al azar (j)
		for (int i = 0; i < deck.size(); i++) {
			int j = (int) Math.floor(Math.random() * i);
			Card tmp = deck.get(i);
			deck.set(i, deck.get(j));
			deck.set(j, tmp);
		}

		// Muestra por consola las 5 primeras cartas tras mezclar
		for (int i = 0; i < 5; i++) {
			System.out.println(deck.get(i));
		}
	}
}
