package dulces;

public abstract class Dulce {
	
	protected final String nombre;
	protected double peso;
	protected static int dulcesCreados=0;
	protected int dulceNumero;
	
	public Dulce(String nombre, double peso) {
		this.nombre=nombre;
		this.peso=peso;
		dulcesCreados++;
		dulceNumero=dulcesCreados;
	}
	
	public abstract void elaborar();
	
	public String toString() {
		//#1 Chocolate - 1.25 kg
		return "#"+dulceNumero+" "+nombre+" - "+peso+" kg";
	}
	
	public static int getDulcesCreados() {
		return dulcesCreados;
	}

}
