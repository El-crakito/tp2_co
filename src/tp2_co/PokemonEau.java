package tp2_co;

public class PokemonEau extends Pokemon {

	public PokemonEau(String nom) {
		super(nom, TypePokemon.EAU);
	}

	@Override
	public void attaquer(Pokemon p) {
		this.log("J'attaque " + p.getNom() + " : " + this.getType() + " vs " + p.getType());
		p.subir(this);
	}

	@Override
	public void subir(Pokemon p) {
		switch (p.getType()) {
			case PLANTE -> {
				this.log("C'est très efficace !");
				this.perdreVie(p.getAtk() * 2);
			}
			case FEU, EAU -> {
				this.log("C'est peu efficace...");
				this.perdreVie( Math.max(1, p.getAtk() / 2));
			}
			default -> this.perdreVie(p.getAtk());
		}
	}
}