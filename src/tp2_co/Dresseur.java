package tp2_co;

public class Dresseur {
	private String nom;
	private int argent;
	private SacADos sacADos;

	public Dresseur(String nom) {
		this.nom = nom;
		this.argent = 150;
		this.sacADos = new SacADos(this);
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

	@Override
	public String toString() {
		return "Je m'appelle " + this.nom
				+ "\n\tj'ai " + this.getNbPokemons() + " Pokemons !"
				+ "\n\tje possède " + this.argent + " $";
	}
}