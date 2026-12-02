package dulces;

public interface Congelable {

	public static final int TEMPERATURA_CONGELACION=-18;
	
	default void congelar() {
		System.out.println("Congelando a "+TEMPERATURA_CONGELACION);
	}

}
