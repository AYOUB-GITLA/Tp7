package tp7.exercice.exo1;

public abstract class Employe {
	
	protected String nom, prenom;

	/**
	 * @param nom
	 * @param prenom
	 */
	public Employe(String nom, String prenom) {
		super();
		this.nom = nom;
		this.prenom = prenom;
	}

	public abstract double calculerSalaire();
	@Override
	public String toString() {
		 return nom + " " + prenom 
	             + " → Salaire = " 
	             + String.format("%.2f", calculerSalaire()) + "€";	}


}
