package tp7.exercice.exo1;

public class EmployeSalarie extends Employe {
    protected double salaireMensuel;

	/**
	 * @param nom
	 * @param prenom
	 * @param salaireMensuel
	 */
	public EmployeSalarie(String nom, String prenom, double salaireMensuel) {
		super(nom, prenom);
		this.salaireMensuel = salaireMensuel;
	}

	@Override
	public double calculerSalaire() {
		return salaireMensuel;	}


}
