package tp2_co;

public class Maintest {
	private static void testPokemon() {
		System.out.println("\n test initialisation");
		Pokemon0 p1 = new Pokemon0("Tyranocif");
		Pokemon0 p2 = new Pokemon0("Minautope");
		p1.log(p1.toString());
		p2.log(p2.toString());
		p1.attaquer(p2);
		p2.log(p2.toString());
	}

	private static void testPokemonTypes() {
		/*System.out.println("\n test type");
		PokemonEau eau = new PokemonEau("Milobelus");
		PokemonFeu feu = new PokemonFeu("gruikui");
		eau.log(eau.toString());
		feu.log(feu.toString());
		eau.attaquer(feu);
		feu.attaquer(eau);
		eau.log(eau.toString());
		feu.log(feu.toString());*/
		
		System.out.println("\nTEST DRESSEURS\n");
		Dresseur red = new Dresseur("Red");
		red.log(red.toString());
		red.capturerPokemons();
		red.log(red.toString());
		Dresseur blue = new Dresseur("Blue");
		blue.log(blue.toString());
		blue.capturerPokemons();
		blue.log(blue.toString());
		System.out.println("\nCOMBAT !\n");
		red.combatre(blue);
		red.log(red.toString());
		blue.log(blue.toString());
		
		System.out.println("\nTEST EKIP\n");
		System.out.println("\nNombre total de dresseurs : " + Dresseur.nbDresseurs);
		for (Equipe e : Equipe.values()) {
			System.out.println("Equipe " + e + " : " + Dresseur.nbParEquipe[e.ordinal()] + " dresseur(s)");
		}
		}
		
	
	
	public static void main (String []args) {
		testPokemon();
		testPokemonTypes();

}
}
