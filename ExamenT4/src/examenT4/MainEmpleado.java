package examenT4;

import java.util.Scanner;

public class MainEmpleado {

	public static Scanner sc = new Scanner(System.in);
	public static ListadoEmpleados empleado = new ListadoEmpleados();
	
	public static void main(String[] args) {

		//La opcion del menu elegida
		int opcion;
		
		//El DNI del empleado
		String dni;
		
		//El nombre del empleado
		String nombre;

		//El salario base
		double salarioBase;
		
		//El porcentaje de bonificación
		double porcentajeBonificacion;
		
		//La horas extras realizadas
		double horasExtrasRealizadas;
		
		// Precio horas extras
		double precioHoraExtra;
		
		//El usuario tendra que elegir una de las opciones del menú
		do {
			opcionesMenu();
			opcion = sc.nextInt();
			
			switch(opcion) {
			case 1 -> {
				sc.nextLine();
				
				System.out.println("Introduzca el DNI del empleado: ");
				dni = sc.nextLine();
				
				System.out.println("Introduzca el nombre del empleado: ");
				nombre = sc.nextLine();
				
				System.out.println("Introduzca el salario base: ");
				salarioBase = sc.nextDouble();
				
				System.out.println("Introduzca, en decimales, el porcentaje de bonificación: ");
				porcentajeBonificacion = sc.nextDouble();
				
				if (verificarYAnadirEmpleado(dni, nombre, salarioBase, porcentajeBonificacion)) {
					System.out.println("Se ha anadido el empleado correctamente");
				} else {
					System.out.println("No se ha podido añadir el empleado a la lista");
				}
			}
			case 2 -> {
				if (empleado.listarTodos().isEmpty()) {
					System.out.println("La lista esta vacia");
				} else {
					System.out.println(empleado.listarTodos());
				}
			}
			case 3 -> {
				sc.nextLine();
				
				System.out.println("Introduzca el DNI del empleado: ");
				dni = sc.nextLine();
				
				if (empleado.buscarPorDni(dni) == null) {
					System.out.println("El dni que busca no se encuentra en la lista");
				} else {
					System.out.println(empleado.buscarPorDni(dni));
				}
			}
			case 4 -> {
				sc.nextLine();
				
				System.out.println("Introduzca el DNI del empleado: ");
				dni = sc.nextLine();
				
				System.out.println("Introduzca las horas extras realizadas: ");
				horasExtrasRealizadas = sc.nextDouble();
				
				if (empleado.modificarHorasExtrasRealizadas(dni, horasExtrasRealizadas)) { // Falta por crear el método
					System.out.println("Las horas extras se han modificado correctamente");
				} else {
					System.out.println("No se han podido modificar las horas extras porque el empleado no existe en la lista");
				}
			}
			case 5 -> {
				sc.nextLine();
				
				System.out.println("Introduzca el dni del empleado: ");
				dni = sc.nextLine();
				
				do {
					System.out.println("Introduzca el nuevo porcentaje de bonificación, que debe valer entre 0 y 0.30 y en decimales: ");
					porcentajeBonificacion = sc.nextDouble();
				} while (porcentajeBonificacion > 0.30 || porcentajeBonificacion < 0);
				
				if (empleado.modificarPorcentajeBonificacion(dni, porcentajeBonificacion)) {
					System.out.println("Se ha modificado la bonificación correctamente");
				} else {
					System.out.println("No se ha podido modificar la bonificación");
				}
			}
			case 6 -> {
				System.out.println("Introduzca el precio por horas extras: ");
				precioHoraExtra = sc.nextDouble();
				
				modificarPrecioHoraExtra(precioHoraExtra);
				
				System.out.println("Se ha modificado el precio por horas extras correctamente");
			}
			case 7 -> {
				sc.nextLine();
				
				System.out.println("Introduzca el DNI del empleado: ");
				dni = sc.nextLine();
				
				if (empleado.eliminarPorDni(dni)) {
					System.out.println("Se ha eliminado el empleado correctamente de la lista");
				} else {
					System.out.println("No se ha podido eliminar el empleado de la lista");
				}
			}
			case 8 -> mostrarEstadisticas();
			case 9 -> System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
			default -> System.out.println("La opcion elegida no existe en el menu mostrado");
			}
		}  while (opcion != 9);

	}
	
	/**
	 * Muestra el menu principal por pantalla
	 */
	public static void opcionesMenu() {
		System.out.println();
		System.out.println("1. Añadir empleado");
		System.out.println("2. Listar empleado");
		System.out.println("3. Buscar empleado por DNI");
		System.out.println("4. Modificar horas extra");
		System.out.println("5. Modificar bonificación");
		System.out.println("6. Modificar precio hora extra");
		System.out.println("7. Eliminar empleado");
		System.out.println("8. Ver estadísticas");
		System.out.println("9. Salir");
		System.out.println();
		System.out.println("Elija una de las opciones del menu: ");
	}
	
	/**
	 * Verficar si un empleado esta en la lista y, si no es asi, lo añade
	 * @param dni
	 * @param nombre
	 * @param precioHoraExtra
	 * @param porcentajeBonificacion
	 * @return Una cadena que muestra si se ha podido anadir el empleado o no a la lista
	 */
	public static boolean verificarYAnadirEmpleado(String dni, String nombre, double precioHoraExtra, double porcentajeBonificacion) {
		boolean empleadoAnadido = false;
		boolean empleadoExiste = false;
		
		for (Empleado empleado : empleado.listaEmpleado) {
			if (empleado.getDni().equalsIgnoreCase(dni)) {
				empleadoExiste = true;
			}
		}
		
		if (!empleadoExiste) {
			empleado.listaEmpleado.add(new Empleado(dni, nombre, precioHoraExtra, porcentajeBonificacion));
			empleadoAnadido = true;
		}
		
		return empleadoAnadido;
	}
	
	/**
	 * Modifica el precio por horas extras realizadas de todos los empleados
	 * @param precioHoraExtra
	 */
	public static void modificarPrecioEmpleado(double precioHoraExtra) {
		//Recorremos la lista para cambiar el precio en todos los elementos de esta
		for (Empleado empleado : empleado.listaEmpleado) {
			empleado.setPrecioHoraExtra(precioHoraExtra);
		}
	}
	
	public static void mostrarEstadisticas() {
		System.out.println("El salario total obtenido es " + empleado.calcularSaldoTotalObtenido());
		
		if (empleado.listarEmpleadoPremium().isEmpty()) {
			System.out.println("La lista con los vehiculos cuyo porcentaje de recargo es mayor al 12% esta vacia");
		} else {
			System.out.println(empleado.listarEmpleadoPremium());
		}
	}

}
