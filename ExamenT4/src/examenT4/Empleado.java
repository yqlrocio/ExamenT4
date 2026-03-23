package examenT4;

public class Empleado {
	
	private String dni;
	private String nombre;
	private double salarioBase;
	private double porcentajeBonificacion;
	private double precioHoraExtra;
	private double horasExtrasRealizadas;
	
	Empleado(){
		this.dni = dni;
		this.nombre = nombre;
		this.salarioBase = salarioBase;
		this.porcentajeBonificacion = porcentajeBonificacion;
		this.precioHoraExtra = precioHoraExtra;
		this.horasExtrasRealizadas = horasExtrasRealizadas;
	}
	
	Empleado(String dni, String nombre, double precioHoraExtra, double porcentajeBonificacion){
		this.dni = dni;
		this.nombre = nombre;
		this.porcentajeBonificacion = porcentajeBonificacion;
		this.precioHoraExtra = precioHoraExtra;
	}

	// =============================
	// 	    GETTERS Y SETTERS
	// =============================
	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public double getPorcentajeBonificacion() {
		return porcentajeBonificacion;
	}

	public double getPrecioHoraExtra() {
		return precioHoraExtra;
	}

	public double getHorasExtrasRealizadas() {
		return horasExtrasRealizadas;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public void setPorcentajeBonificacion(double porcentajeBonificacion) {
		this.porcentajeBonificacion = porcentajeBonificacion;
	}

	public void setPrecioHoraExtra(double precioHoraExtra) {
		this.precioHoraExtra = precioHoraExtra;
	}

	public void setHorasExtrasRealizadas(double horasExtrasRealizadas) {
		this.horasExtrasRealizadas = horasExtrasRealizadas;
	}

	/**
	 * Este metodo calcula el importe de bonificación
	 * @param salararioBase
	 * @param porcentajeBonificacion
	 * @return El valor de ese importe
	 */
	public double bonificacionFinal(double salararioBase, double porcentajeBonificacion) {
		
		//El importe de bonificación final
		double importeBonificacionFinal;
		
		//Calculo para obtener el importe
		importeBonificacionFinal = (salararioBase*porcentajeBonificacion)/100;
		
		return importeBonificacionFinal;
	}
	/**
	 * Calcula las horas extras por el precio de horas extras
	 * @param horasExtrasRealizadas
	 * @param precioHoraExtra
	 * @return El valor de ese salario de horas extras
	 */
	public double salarioHorasExtras(double horasExtrasRealizadas, double precioHoraExtra) {
		
		//El valor de ese salario de horas extras
		double salarioDeHorasExtras;
		
		//Calculo para obtener ese valor
		salarioDeHorasExtras = horasExtrasRealizadas*precioHoraExtra;
		
		return salarioDeHorasExtras;
	}
	
	/**
	 * Calcula el salario total generado (salario base+bonificación+complemento horas extras)
	 * @param salarioBase
	 * @param bonificación
	 * @param complementoHorasExtra
	 * @return El valor de ese salario total
	 */
	public double salarioTotalPorHorasExtra(double salarioBase, double bonificación, double complementoHorasExtra) {
		
		//El valor del salario total generado por las horas extras
		double salarioTotalDeHorasExtraCompletas;
		
		//Calculo para obtener dicho valor
		salarioTotalDeHorasExtraCompletas = salarioBase + bonificación + complementoHorasExtra;
		
		return salarioTotalDeHorasExtraCompletas;
	}
	
	/**
	 * Devuelve una cadena con los datos del empleado
	 */
	public String toString() {
		String datosEmpleado = dni + " - " + nombre + "\n Salario base: " + salarioBase + " | Bonificación: " + bonificacionFinal (salarioBase , porcentajeBonificacion) + " (" + porcentajeBonificacion*100 + ") \n Horas extras: " + horasExtrasRealizadas + " | Total generado: " + salarioTotalPorHorasExtra(salarioBase, bonificacionFinal(salarioBase, porcentajeBonificacion), salarioHorasExtras(horasExtrasRealizadas, precioHoraExtra));
		return datosEmpleado;
	}
	
	/**
	 * Devuelve true si ambos DNI es la misma, y false si esta es distinta
	 */
	public boolean equals(Object objeto) {
		//El booleano que indifcara si dos coches son iguales
		boolean mismoDni = false;
		
		//El casteo
		Empleado otroDni = (Empleado) objeto;
		
		//Si dos DNI es la misma, se consideran iguales
		if (this.dni.equalsIgnoreCase(otroDni.dni)) {
			mismoDni =  true;
		}
		
		return mismoDni;
	}
	
	/**
	 * Establece si el porcentaje es superior al 15% o no
	 * @param porcentajeBonificacion
	 * @return True si el porcentaje es mayor, false si es menor
	 */
	public boolean porcentajeBonificacionSuperior(double porcentajeBonificacion) {
		boolean porcentajeMayor = false;
		
		//Si el porcentaje de bonificación es superior a 15, el booleano será true
		if (porcentajeBonificacion > 0.15) {
			porcentajeMayor = true;
		}
		
		return porcentajeMayor;
	}

}
