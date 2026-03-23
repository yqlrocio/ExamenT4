package examenT4;

import java.util.ArrayList;

public class ListadoEmpleados {

		//La clase que va a contener la lista de todos los coches
		ArrayList <Empleado> listaEmpleado;
		
		//La lista que va a contener a aquellos empleados con un porcentaje de bonificación superior al 15%
		ArrayList <Empleado> listaEmpleadoPremium;
		
		// =============================
		// 	    CONSTRUCTORES
		// =============================
		ListadoEmpleados(){ // Error: falta return, pero se encuentra debajo
			listaEmpleado = new ArrayList<>();
			listaEmpleadoPremium = new ArrayList<>();
		}
		
		ListadoEmpleados(ArrayList <Empleado> listaEmpleado, ArrayList <Empleado> listaEmpleadoPremium){
			this.listaEmpleado = listaEmpleado;
			this.listaEmpleadoPremium = listaEmpleadoPremium;
		}
		
		/**
		 * Anade un objeto empleadp a la lista
		 * @param empleado
		 * @return True si este se ha podido añadir, y false si no ha podido ser
		 */
		public boolean anadirEmpleado(Empleado empleado) {
			boolean empleadoAnadido = false;
			
			if(listaEmpleado.add(empleado)) {
				empleadoAnadido = true;
			};
			
			return empleadoAnadido;
		}
		
		/**
		 * Muestra la lista que contiene todos los empleados
		 * @return la porpia lista listaEmpleado
		 */
		ArrayList <Empleado> listarTodos() {
			return listaEmpleado;
		}
		
		/**
		 * Busca un empleado a partir de su DNI
		 * @param dni
		 * @return El objeto empleado, o null en caso de que no encuentre el DNI en la lista
		 */
		public Object buscarPorDni(String dni) {
			Object empleadoEncontrado = null;
			
			//Recorremos la lista en busca del empleado cuyo dni tenemos
			for (Empleado empleado : listaEmpleado) {
				if (empleado.getDni().equalsIgnoreCase(dni)) {
					empleadoEncontrado = empleado;
				}
			}
			
			return empleadoEncontrado;
		}
		
		/**
		 * Modifica las horas extras que se ha realizado por el empleado
		 * @param matricula
		 * @param dias
		 * @return True si se han podido modificar los dias, false si no
		 */
		public boolean modificarHorasExtra(String dni, double horasExtrasRealizadas) {
			boolean horasRealizadas = false;
			
			//Si se encuentra el DNI en la lista, se podran modificar las horas extras
			for (Empleado empleado : listaEmpleado) {
				if (empleado.getDni().equalsIgnoreCase(dni)) {
					empleado.setHorasExtrasRealizadas(horasExtrasRealizadas);
					horasRealizadas = true;
				}
			}
			
			return horasRealizadas;
		}
		
		/**
		 * Modifica la bonificación que tiene un empleado
		 * @param dni
		 * @param bonificacion
		 * @return True si se ha podido modificar dicha bonificacion, false si no
		 */
		public boolean modificarBonificacion(String dni, double bonificacion) {
			boolean bonificacionModificado = false;
			
			//Si se encuentra el DNI en la lista, se podra modificar la bonificación
			for (Empleado empleado : listaEmpleado) {
				if (empleado.getDni().equalsIgnoreCase(dni)) {
					empleado.setPorcentajeBonificacion(bonificacion);
					bonificacionModificado = true;
				}
			}
			
			return bonificacionModificado;
		}
		
		/**
		 * Elimina un empleado si su DNI se encuentra en la lista
		 * @param dni
		 * @return True si se ha podido eliminar el empleado y false si no
		 */
		public boolean eliminarPorDni(String dni) {
			
			//Si se encuentra el DNI insertada, se eliminara al empleado de la lista
			return listaEmpleado.removeIf(cualquierDni -> cualquierDni.getDni().equalsIgnoreCase(dni));
		}
		
		/**
		 * Calcula la suma total de las bonificaciones de todos los empleados
		 * @return El valor de esa suma
		 */
		public double calcularGastoBonificaciones() {
			
			//La suma de todos las bonificaciones
			double sumaTotal = 0;
			
			//Se recorre toda la lista con el objetivo de sumar todas las bonificaciones premium de esta
			for (Empleado empleado : listaEmpleado) {
				sumaTotal += empleado.salarioHorasExtras(empleado.getHorasExtrasRealizadas(), empleado.getPrecioHoraExtra());
			}
			
			return sumaTotal;
		}
		
		/**
		 * Devuelve una lista con los empleados cuya bonificación sea mayor al 15%
		 * @return La propia lista con dichos empleados
		 */
		ArrayList <Empleado> listarVehiculosPremium(){
			//Si un vehiculo de la listaVehiculos tiene un porcentaje mayor al 12%, se anadira a la listaVehiculosPremium
				for (Empleado empleado : listaEmpleado) {
					if (empleado.getPorcentajeBonificacion() > 0.15) {
						listaEmpleadoPremium.add(empleado);
					}
				}
				
				return listaEmpleadoPremium;
			}

		}
