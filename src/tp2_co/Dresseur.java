package tp2_co;

import java.util.Random;

public class Dresseur {
	public static int nbDresseurs = 0;
	public static int[] nbParEquipe = new int[Equipe.values().length];

	private String nom;
	private int argent;
	private Equipe equipe;
	private SacADos sacADos;
	private static Random random = new Random();

	public Dresseur(String nom) {
		this.nom = nom;
		this.argent = 150;
		this.sacADos = new SacADos(this);
		this.choixEquipe();
		nbDresseurs++;
		nbParEquipe[this.equipe.ordinal()]++;
	}

	private void choixEquipe() {
		Equipe[] equipes = Equipe.values();
		this.equipe = equipes[random.nextInt(equipes.length)];
	}
	public String getNom() {
		return this.nom;
	}

	public int getNbPokemons() {
		return this.sacADos.getNbPokemons();
	}

	public Pokemon getNextPokemon() {
		return this.sacADos.getNextPokemon();
	}

	public void prendreArgent(Dresseur adversaire) {
		int montant = Math.min(10, adversaire.argent);
		adversaire.argent -= montant;
		this.argent += montant;
	}

	public void capturerPokemons() {
		this.sacADos.capturerPokemons();
	}

	public boolean peutCombatre() {
		return this.argent > 0 && this.sacADos.peutCombatre();
	}

	public void combatre(Dresseur adversaire) {
		this.sacADos.combatre(adversaire);
	}

	public void pokeCenter() {
		this.sacADos.pokeCenter();
	}

	private String prefixe() {
		return "[Dresseur " + this.nom + "] : ";
	}

	public void log(String msg) {
		System.out.println(this.prefixe() + msg);
	}

	public String toString() {
		return "Je m'appelle " + this.nom
				+ "\n\tj'ai " + this.getNbPokemons() + " Pokemons !"
				+ "\n\tj'appartiens à l'équipe " + this.equipe
				+ "\n\tje possède " + this.argent + " $";
	}
}