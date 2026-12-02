package dulces;

public class Tarta extends Dulce implements Congelable {
	
	private Masa m;
	
	public Tarta(String nombre, double peso, Masa m) {
			super(nombre, peso);
			this.m=m;
	}


	public void elaborar() {
		// #1 Chocolate - 1.25 kg - masa de hojaldre (300 g)
		System.out.println("#"+dulceNumero+" "+nombre+" - "+peso+" kg - "+m);
	}

}
