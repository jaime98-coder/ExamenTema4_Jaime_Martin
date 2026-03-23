package gestionempleados;

import java.util.ArrayList;

/**
 * Clase ListadoEmpleados que contiene todos los métodos necesarios para
 * gestionar a los empleados
 */
public class ListadoEmpleados {
	private ArrayList<Empleado> listaEmpleados;

	/**
	 * Constructor vacio de parametros de entrada para crear un ArrayList de
	 * Empleado
	 */
	public ListadoEmpleados() {
		listaEmpleados = new ArrayList<Empleado>();
	}

	/**
	 * Método para buscar empleado por DNI
	 * 
	 * @param dni
	 * @return
	 */
	public Empleado buscarPorDni(String dni) {
		Empleado empleadoBuscado = null;
		for (Empleado empleado : listaEmpleados) {
			if (empleado.sonIguales(dni)) {
				empleadoBuscado = empleado;
				break;
			}
		}
		return empleadoBuscado;
	}

	/**
	 * Método para añadir un empleado.
	 * 
	 * @param dni.                    Parametro comparador, si el dni no existe ya
	 *                                (buscandolo mediante el método buscarPorDni)
	 *                                se añadirá, si ya existe no se creará
	 * @param nombre.                 Nombre del empleado
	 * @param salarioBase.            Salario Base en euros del empleado.
	 * @param porcentajeBonificacion. Porcentaje de bonificación del empleado.
	 * @param horasExtrasRealizadas.  Horas extras realizadas.
	 * @return empleadoAnadido. El empleado creado y añadido a la listaEmpleado
	 */
	public boolean anadirEmpleado(String dni, String nombre, double salarioBase, double porcentajeBonificacion,
			int horasExtrasRealizadas) {
		boolean empleadoAnadido = false;
		Empleado empleadoAAnadir = buscarPorDni(dni);
		if (empleadoAAnadir == null) {
			empleadoAAnadir = new Empleado(dni, nombre, salarioBase, porcentajeBonificacion, horasExtrasRealizadas);
			listaEmpleados.add(empleadoAAnadir);
			empleadoAnadido = true;
		}
		return empleadoAnadido;
	}

	/**
	 * Método para listar empleado. Si está vacia la lista imprimria mensaje vacío.
	 * Si hay empleados en ella, imprimirá los detalles completos
	 */
	public void listarEmpleados() {
		if (listaEmpleados.isEmpty()) {
			System.out.println("La lista de empleado está vacía.");
		} else {
			for (Empleado empleado : listaEmpleados) {
				System.out.println(empleado.toString());
			}
		}
	}

	/**
	 * Método para modificar las horas extras del empleado (en el caso de que
	 * exista) mediante el setHorasExtrasRealizadas
	 * 
	 * @param dni.        Parametro de entrada para poder buscar si el empleado
	 *                    existe mediante su dni y el método buscarPorDni()
	 * @param horasExtra. Parametro de entrada al que quieres modificar las horas
	 *                    extras
	 * @return True --> Si se pudo modificar las horas extras del empleado. False
	 *         --> No se pudo modificar las horas extras
	 */
	public boolean modificarHorasExtra(String dni, int horasExtra) {
		boolean horasExtrasModificadas = false;
		Empleado empleadoAModificar = buscarPorDni(dni);
		if (empleadoAModificar != null) {
			empleadoAModificar.setHorasExtrasRealizadas(horasExtra);
			horasExtrasModificadas = true;
		}
		return horasExtrasModificadas;
	}

	/**
	 * Método para modificar el porcentaje de bonificación.
	 * 
	 * @param dni.                         Parametro de entrada para localizar al
	 *                                     empleado.
	 * @param nuevoPorcentajeBonificacion. Nuevo porcentaje de bonificación que
	 *                                     contendrá el empleado.
	 * @return True --> Si el dni introducido coincide con el de la listaEmpleados,
	 *         se modificará la bonificación. False --> Si el dni introducido no
	 *         coincide, no hará nada
	 */
	public boolean modificarBonificacion(String dni, double nuevoPorcentajeBonificacion) {
		boolean bonificacionModificada = false;
		Empleado empleadoAModificar = buscarPorDni(dni);
		if (empleadoAModificar != null) {
			empleadoAModificar.setPorcentajeBonificacion(nuevoPorcentajeBonificacion);
			bonificacionModificada = true;
		}
		return bonificacionModificada;
	}

	/**
	 * Método para eliminar a un empleado si el dni introducido corresponde el dni
	 * de alguno de la lista.
	 * 
	 * @param dni. Parametro de entrada para localizar al empleado en la lista.
	 * @return True --> Empleado eliminado correctamente (dni coincide). False -->
	 *         El empleado no se eliminó, porque el dni no coincide con ninguno de
	 *         la lista
	 */
	public boolean eliminarPorDni(String dni) {
		boolean empleadoEliminado = false;
		Empleado empleadoAEliminar = buscarPorDni(dni);
		if (empleadoAEliminar != null) {
			listaEmpleados.remove(empleadoAEliminar);
			empleadoEliminado = true;
		}
		return empleadoEliminado;
	}

	/**
	 * Método que devuelve la suma total DE LAS BONIFICACIONES en euros
	 * 
	 * @return sumaBonificaciones. Importe en euros de las bonificaciones de los
	 *         empleados
	 */
	public double calcularGastoBonificaciones() {
		double sumaBonificaciones = 0;
		for (Empleado empleado : listaEmpleados) {
			sumaBonificaciones += empleado.importeBonificacion();
		}
		return sumaBonificaciones;
	}

	/**
	 * Método para imprimir el listado de empleados con una bonificacion superior al
	 * 15%
	 */
	public void listarEmpleadosAltoDesempenio() {
		boolean hayAlgunEmpleadoAltoDesempenio = false;

		for (Empleado empleadoAltoDesempenio : listaEmpleados) {
			if (empleadoAltoDesempenio.bonificacionSuperiorAl15()) {
				System.out.println(empleadoAltoDesempenio.toString());
				hayAlgunEmpleadoAltoDesempenio = true;
			}
		}
		if (!hayAlgunEmpleadoAltoDesempenio) {
			System.out.println("No hay ningún empleado con alto desempeño (superior al 15%)");
		}
	}

}
