package dulces;

public class Masa {
	
	private String tipo;
	private int peso;
	
	public Masa(String tipo, int peso) {
		this.tipo = tipo;
		this.peso = peso;
	}
	
	public String toString() {
		return "masa de "+tipo+" ("+peso+" gramos)";
	}


}
