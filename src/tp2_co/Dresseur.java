package tp2_co;
import java.util.ArrayList;

public class Dresseur {
	private String nom ; 
	private int pokedolards;
	private Sac sacoche;
	private  final static int  maxpoke = 3;
	
	public Dresseur(String s) {
		this.nom=s;
		this.pokedolards=0;
	}
	
	public String getNom() {return this.nom;}
	public void capturerPoke(Pokemon p ) {
		
	}

}
