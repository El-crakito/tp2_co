package tp2_co;
import java.util.Random;

public abstract class Pokemon {
	private String nom ; 
	private int niveau ; 
	private final static int nivMax=50;
	private TypePokemon type;
	protected int hp ; 
	private int atk ;
	private static java.util.Random random = new Random();
	private final static int niveauMax = 50;

	

	
	
	public Pokemon(String nom, TypePokemon type) {
		this.nom = nom;
		this.type = type;
		this.initNiveau(random.nextInt(1, 11));
	}

	protected void initNiveau(int niveau) {
		this.niveau = Math.min(niveau, niveauMax);
		this.hp = 2 * this.niveau;
		this.atk = (this.niveau / 2) + 1;
	}

	protected void perdreVie(int dommages) {
		this.hp -= dommages;
		if (this.hp < 0) {
			this.hp = 0;
		}
	}
	
	
	public String getNom() {return this.nom; }
	public int getNiveau()  {return this.niveau;}
	public int getHp() {return this.hp;}
	public int getAtk() {return this.atk;}
	public TypePokemon getType() {return this.type;}
	
	public boolean isKO() {
		return this.hp <= 0;
	}
	private String prefixe() {
		return "[Pokemon " + this.nom + "] : ";
	}
	public abstract void attaquer(Pokemon p);
	public abstract void subir(Pokemon p);
	public void soigner() {
		this.hp=2*this.niveau;
	}
	
	public void log(String msg) {
		System.out.println(this.prefixe() + msg);
	}
	public String toString() {
		
		return (" je m'apelle  : "+ this.nom + "!" + 
				" je suis de type : " +this.type +
				" Je suis de niveau : "+this.niveau + 
				" posséde : "+this.hp +"hp " +
				" et ma puissance d'attaque est :  "+this.atk+"atk");
	}
}
