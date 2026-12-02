package dulces;

/**
 * Interfaz que deben implementar los métodos que son congelables
 */
public interface Congelable {

	/**
	 * Temperatura de congelación
	 */
	public static final int TEMPERATURA_CONGELACION=-18;
	
	/**
	 * Todos los dulces por defecto se congelan a TEMPERATURA_CONGELACION
	 */
	default void congelar() {
		System.out.println("Congelando a "+TEMPERATURA_CONGELACION);
	}

}
