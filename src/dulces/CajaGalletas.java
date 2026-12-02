package dulces;

/**
 * Clase final que representa una caja de galletas
 */
public final class CajaGalletas extends Dulce {

	
	/**
	 * Número de galletas que contiene la caja
	 */
	private int numeroGalletas;
	
	/**
	 * Constructor con 12 galletas
	 * @param nombre Tipo de galletas que contiene
	 * @param peso Peso total de la caja
	 */
	public CajaGalletas(String nombre, double peso) {
		super(nombre, peso);
		numeroGalletas=12;
	}
	
	/**
	 * Constructor con un número concreto de galletas
	 * @param nombre Tipo de galletas
	 * @param peso Peso total de la caja
	 * @param numeroGalletas Número de galletas
	 */
	public CajaGalletas(String nombre, double peso, int numeroGalletas) {
		super(nombre, peso);
		this.numeroGalletas=numeroGalletas;
	}

	public void elaborar() {
		// Horneando la caja de galletas María con 12 galletas.
		System.out.println("Horneando la caja de galletas "+nombre+" con "+numeroGalletas+" galletas.");
	}

	public String toString() {
		//#2 María - 0.5 kg - 12 galletas
		return "#"+dulceNumero+" "+nombre+" - "+peso+" - "+numeroGalletas+" galletas";
	}

	
}
