package aplicacion;

import java.util.Scanner;

import dulces.*;

public class Aplicacion {

	public Aplicacion() {
		System.out.println(Dulce.getDulcesCreados());
		System.out.println(Congelable.TEMPERATURA_CONGELACION);
		Masa m=new Masa("Hojaldre",300);
		Scanner s=new Scanner(System.in);
		System.out.println("Nombre?");
		String nombre=s.next();
		System.out.println("Peso?");
		double peso=s.nextDouble();
		Tarta t=new Tarta(nombre, peso, m);
		CajaGalletas maria=new CajaGalletas("Maria",0.5);
		CajaGalletas avena=new CajaGalletas("Avena",0.75,24);
		t.elaborar();
		maria.elaborar();
		avena.elaborar();
		t.congelar();
		System.out.println(t);
		System.out.println(maria);
		System.out.println(avena);
		System.out.println(Dulce.getDulcesCreados());
		s.close();
	}
	
	public static void main(String[] args) {
		Aplicacion a=new Aplicacion();
	}

}
