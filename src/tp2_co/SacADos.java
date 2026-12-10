package tp2_co;

import java.util.ArrayList;
import java.util.Random;

public class SacADos {
	private Dresseur dresseur;
	private ArrayList<Pokemon> pokemons;
	private Pokeball ball;
	private static final int MAX_POKEMONS = 3;
	private static Random random = new Random();

	public SacADos(Dresseur dresseur) {
		this.dresseur = dresseur;
		this.pokemons = new ArrayList<>();
		this.ball = new Pokeball(dresseur);
	}

	public int getNbPokemons() {
		return this.pokemons.size();
	}

	public void capturerPokemons() {
		int placesDispo = MAX_POKEMONS - this.getNbPokemons();
		if (placesDispo <= 0) {
			return;
		}
		int nbACapturer = random.nextInt(1, placesDispo + 1);
		for (int i = 0; i < nbACapturer; i++) {
			Pokemon p = this.ball.capturerPokemons(this.getNbPokemons());
			this.pokemons.add(p);
			this.dresseur.log("Capture du pokémon " + p.toString());
		}
	}

	public Pokemon getNextPokemon() {
		for (Pokemon p : this.pokemons) {
			if (!p.isKO()) {
				return p;
			}
		}
		return null;
	}

	public boolean peutCombatre() {
		return this.getNextPokemon() != null;
	}

	public void combatre(Dresseur adversaire) {
		this.dresseur.log("C'est une belle journée. " + adversaire.getNom() + " je te défie en duel !");

		while (this.dresseur.peutCombatre() && adversaire.peutCombatre()) {
			Pokemon monPoke = this.getNextPokemon();
			Pokemon advPoke = adversaire.getNextPokemon();

			while (!monPoke.isKO() && !advPoke.isKO()) {
				monPoke.attaquer(advPoke);
				if (!advPoke.isKO()) {
					advPoke.attaquer(monPoke);
				}
			}

			if (advPoke.isKO()) {
				this.dresseur.log(advPoke.getNom() + " est KO !");
			} else {
				adversaire.log(monPoke.getNom() + " est KO !");
			}
		}

		if (this.dresseur.peutCombatre()) {
			this.dresseur.prendreArgent(adversaire);
			this.dresseur.log("Hé hé ! Je t'ai battu !");
		} else {
			adversaire.prendreArgent(this.dresseur);
			adversaire.log("Hé hé ! Je t'ai battu !");
		}
	}

	public void pokeCenter() {
		for (Pokemon p : this.pokemons) {
			p.soigner();
		}
	}
}