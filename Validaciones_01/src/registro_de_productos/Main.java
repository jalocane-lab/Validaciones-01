package registro_de_productos;

import java.util.Scanner;

public class Main {
		

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		String codigo = null;
		String nombre = "Tornillos";
		double precio;
		String categoria;
		
		System.out.println("-------------------------------------"  );
		System.out.println("-- Sistema de gestiòn de productos --"  );
		System.out.println("-------------------------------------"  );
		System.out.println("");
		
		while (true) {
			System.out.println("- Por favor ingrese el còdigo del producto que desea ingresar (8 caracteres alfanumericos):");
			codigo = sc.nextLine();
			if (codigo.matches("^[A-Za-z0-9]{8}$") || (codigo.isBlank())) {
				System.out.println("---------------------------------------");
				System.out.println(" --- Código ingresado correctamente ---"  );
				System.out.println("---------------------------------------");
				System.out.println("");				
				break;	
			}			
	}
		
		while (true) {
			System.out.println("- Por favor ingrese el nombre del producto:");
			nombre = sc.nextLine();
			if (!nombre.isEmpty() || (!nombre.isBlank())) {
				System.out.println("---------------------------------------");
				System.out.println(" --- Nombre ingresado correctamente ---"  );
				System.out.println("---------------------------------------");
				System.out.println("");
				break;
			}
		
	}	
 }
}
