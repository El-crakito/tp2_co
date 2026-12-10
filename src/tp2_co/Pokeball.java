package tp2_co;

import java.util.Random;

public class Pokeball {
	private Dresseur dresseur;
	private static Random random = new Random();

	public Pokeball(Dresseur dresseur) {
		this.dresseur = dresseur;
	}

	public Pokemon capturerPokemons(int i) {
		String nomPoke = this.dresseur.getNom() + ": Pokemon" + i;
		int tirage = random.nextInt(3);

		return switch (tirage) {
			case 0 -> new PokemonEau(nomPoke);
			case 1 -> new PokemonFeu(nomPoke);
			default -> new PokemonPlante(nomPoke);
		};
	}
}