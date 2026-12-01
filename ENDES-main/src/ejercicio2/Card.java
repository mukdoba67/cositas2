package ejercicio2;

public class Card {

	// Guardamos el palo y el valor de la carta
	public String suit;
	public String value;

	// Constructor: crea la carta con el palo y el valor que le pasamos
	public Card(String suit, String value) {
		this.suit = suit;
		this.value = value;
	}

	// Devuelve la carta escrita como "palo-valor" para poder leerla al imprimirla
	@Override
	public String toString() {
		return (this.suit + "-" + this.value);
	}
}