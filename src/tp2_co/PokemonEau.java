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
				this.hp -= p.getAtk() * 2;
			}
			case FEU, EAU -> {
				this.log("C'est peu efficace...");
				this.hp -= Math.max(1, p.getAtk() / 2);
			}
			default -> this.hp -= p.getAtk();
		}
		if (this.hp < 0) {
			this.hp = 0;
		}
	}
}