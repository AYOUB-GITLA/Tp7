package tp7.exercice.exo2;

public abstract class FsItem {
	protected String name;

	/**
	 * @param name
	 */
	public FsItem(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public abstract long getSize();

	@Override
	public String toString() {
		return name + " (" + getSize() + " B)";	}

}
