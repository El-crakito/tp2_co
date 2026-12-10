package tp2_co;

public class PokemonPlante extends Pokemon {

	public PokemonPlante(String nom) {
		super(nom, TypePokemon.PLANTE);
	}

	@Override
	public void attaquer(Pokemon p) {
		this.log("J'attaque " + p.getNom() + " : " + this.getType() + " vs " + p.getType());
		p.subir(this);
	}

	@Override
	public void subir(Pokemon p) {
		switch (p.getType()) {
			case FEU -> {
				this.log("C'est très efficace !");
				this.perdreVie(p.getAtk() * 2);
			}
			case EAU , PLANTE -> {
				this.log("C'est peu efficace...");
				this.perdreVie(Math.max(1, p.getAtk() / 2));
			}
			default -> this.perdreVie(p.getAtk());
		}
		if (this.hp < 0) {
			this.hp = 0;
		}
	}
}