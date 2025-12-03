package tp7.exercice.exo1;

public class Vendeur extends EmployeSalarie{
	private double commission;

	/**
	 * @param nom
	 * @param prenom
	 * @param salaireMensuel
	 * @param commission
	 */
	public Vendeur(String nom, String prenom, double salaireMensuel, double commission) {
		super(nom, prenom, salaireMensuel);
		this.commission = commission;
	}
	@Override
    public double calculerSalaire() {
        return salaireMensuel + commission;
    }

}
