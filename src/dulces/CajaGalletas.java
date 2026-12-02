package dulces;

public final class CajaGalletas extends Dulce {


	private int numeroGalletas;
	
	public CajaGalletas(String nombre, double peso) {
		super(nombre, peso);
		numeroGalletas=12;
	}
		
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
