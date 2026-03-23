package gestionempleados;

/**
 * Clase empleado que contiene todos los atributos y métodos necesarios de un
 * empleado en nuestro sistema
 */
public class Empleado {
	private String dni;
	private String nombre;
	private double salarioBase;
	private double porcentajeBonificacion;
	static private double precioHoraExtra = 10;
	private int horasExtrasRealizadas;

	public Empleado(String dni, String nombre, double salarioBase, double porcentajeBonificacion,
			int horasExtrasRealizadas) {
		setDni(dni);
		setNombre(nombre);
		setSalarioBase(salarioBase);
		setPorcentajeBonificacion(porcentajeBonificacion);
		setHorasExtrasRealizadas(horasExtrasRealizadas);
	}

	/**
	 * Constructor vacío por si necesitasemos crear algún empleado desde 0
	 */
	public Empleado() {

	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public double getPorcentajeBonificacion() {
		return porcentajeBonificacion;
	}

	public void setPorcentajeBonificacion(double porcentajeBonificacion) {
		if (porcentajeBonificacion >= 0 && porcentajeBonificacion <= 30) {
			this.porcentajeBonificacion = porcentajeBonificacion;
		} else {
			this.porcentajeBonificacion = 0;
		}
	}

	public static double getPrecioHoraExtra() {
		return precioHoraExtra;
	}

	public static void setPrecioHoraExtra(double precioHoraExtra) {
		Empleado.precioHoraExtra = precioHoraExtra;
	}

	public int getHorasExtrasRealizadas() {
		return horasExtrasRealizadas;
	}

	public void setHorasExtrasRealizadas(int horasExtrasRealizadas) {
		if (horasExtrasRealizadas >= 0) {
			this.horasExtrasRealizadas = horasExtrasRealizadas;
		}
	}

	/**
	 * Método para calcular el importe en euros de la bonificacion (salario base ×
	 * porcentaje bonificación / 100)
	 * 
	 * @return importe en euros de la bonificación
	 */
	public double importeBonificacion() {
		double importeBonificacion;
		importeBonificacion = salarioBase * porcentajeBonificacion / 100;
		return importeBonificacion;
	}

	/**
	 * Método para calcular el importe en euros de las horas extras ( horas extra ×
	 * precio hora extra)
	 * 
	 * @return importeHoraExtra. Importe en euros de las horas extras
	 */
	public double importeHoraExtra() {
		double importeHoraExtra;
		importeHoraExtra = horasExtrasRealizadas * precioHoraExtra;
		return importeHoraExtra;
	}

	/**
	 * Método para calcular el importe del salario total (salario
	 * base+bonificación+complemento horas extra)
	 * 
	 * @return importeSalarioTotal. Devuelve el importe en euros
	 */
	public double importeSalarioTotal() {
		double importeSalarioTotal = 0;
		importeSalarioTotal = salarioBase + importeBonificacion() + importeHoraExtra();
		return importeSalarioTotal;
	}

	/**
	 * Método toString para imprimir tal y como indica el enunciado
	 */
	@Override
	public String toString() {
		return dni + " - " + nombre + " Salario Base: " + salarioBase + " | Bonificacion: " + importeBonificacion()
				+ " (" + porcentajeBonificacion + "%) Horas Extra: " + horasExtrasRealizadas + "| Total Bruto:"
				+ importeSalarioTotal();
	}

	/**
	 * Método para comprobar si son iguales los empleados.
	 * 
	 * @param dni. Parametro de entrada comparativo, si dos empleados coinciden en
	 *             dni, son iguales.
	 * @return True --> Empleados tienen mismo dni, por lo tanto son iguales. False
	 *         --> Empleados tienen diferente dni, por lo tanto NO son iguales
	 */
	public boolean sonIguales(String dni) {
		boolean sonIguales = false;
		if (this.dni.trim().equalsIgnoreCase(dni)) {
			sonIguales = true;
		}
		return sonIguales;

	}

	/**
	 * Método para comprobar si la bonificación es superior al 15%
	 * 
	 * @return True --> Si el porcentaje de bonificacion es mayor al 15. False -->
	 *         Si el porcentaje de bonificación es igual o inferior a 15
	 */
	public boolean bonificacionSuperiorAl15() {
		boolean esBonificacionSuperior15 = false;
		if (porcentajeBonificacion > 15) {
			esBonificacionSuperior15 = true;
		}
		return esBonificacionSuperior15;

	}
}
