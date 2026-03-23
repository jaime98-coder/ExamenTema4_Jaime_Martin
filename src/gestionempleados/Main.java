package gestionempleados;

import java.util.Scanner;

/**
 * Método MAIN donde se interaccionará con el usuario para solicitarle los datos
 * necesarios para cada opción
 */
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ListadoEmpleados miGestor = new ListadoEmpleados();
		int opcionMenu = -1;
		String dniEmpleado;
		String nombreEmpleado;
		double salarioBase;
		double porcentajeBonificacion;
		int horasExtrasRealizadas;
		boolean porcentajeBonificacionValido;

		System.out.println("----------------------------------------------------------");
		System.out.println("BIENVENIDOS AL SISTEMA DE GESTIÓN DE EMPLEADOS AVANZADO");
		System.out.println("----------------------------------------------------------");

		do {
			boolean opcionValida = false;
			System.out.println("----------------------------------------------------------");
			System.out.println("1. Añadir empleado ");
			System.out.println("2. Listar empleados ");
			System.out.println("3. Buscar empleado por DNI");
			System.out.println("4. Modificar horas extras");
			System.out.println("5. Modificar bonificación");
			System.out.println("6. Modificar precio hora extra ");
			System.out.println("7. Eliminar empleado ");
			System.out.println("8. Ver estadísticas (gasto total bonificaciones, empleados alto desempeño)");
			System.out.println("9. Salir");
			while (!opcionValida) {
				System.out.println("----------------------------------------------------------");
				try {
					System.out.print("Seleccione una de las opciones del menú: ");
					opcionMenu = sc.nextInt();
					// Reset de buffer
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("ERROR. Introduce un número para elegir una opción del menú");
					// Limpio el buffer para que se quite la introducción errónea
					sc.nextLine();
				}
				opcionValida = true;
			}

			switch (opcionMenu) {
			case 1: {
				porcentajeBonificacionValido = false;
				System.out.println("-------AÑADIR EMPLEADO-------");
				System.out.println("Introduce los siguientes datos para añadir al empleado: ");
				System.out.println("DNI: ");
				dniEmpleado = sc.nextLine();
				// If-else para comprobar con buscar por dni para evitar que el
				// usuario introduzca todos los datos necesarios para añadir un empleado, si ya
				// hay un dni que tenga ese dni. Mejora de experiencia del usuario
				if (miGestor.buscarPorDni(dniEmpleado) == null) {
					System.out.println("Nombre de empleado:");
					nombreEmpleado = sc.nextLine();
					System.out.println("Salario base: ");
					salarioBase = sc.nextDouble();
					// Reset de buffer
					sc.nextLine();
					System.out.println("Porcentaje de bonificacion: ");
					porcentajeBonificacion = sc.nextDouble();
					// Reset de buffer
					sc.nextLine();
					if (porcentajeBonificacion < 0 || porcentajeBonificacion > 30) {
						System.out.println("ERROR. Porcentaje de bonificación fuera del rango permitido.");
						System.out.println("Saliendo de 'Añadir Empleado', inténtelo de nuevo...");
						break;
					}

					if (miGestor.anadirEmpleado(dniEmpleado, nombreEmpleado, salarioBase, porcentajeBonificacion)) {
						System.out.println("Empleado creado correctamente");
					}
				} else {
					System.out.println("ERROR. El dni introducido coincide con el de otro empleado dado de alta");
				}
				break;
			}
			case 2: {
				System.out.println("-------LISTAR EMPLEADOS-------");
				System.out.println("Listado de empleados dados de alta:");
				miGestor.listarEmpleados();
				break;

			}
			case 3: {
				System.out.println("-------BUSCAR EMPLEADO POR DNI-------");
				System.out.println("Introduce el DNI del empleado que deseas buscar:");
				dniEmpleado = sc.nextLine();
				Empleado empleadoBuscado = miGestor.buscarPorDni(dniEmpleado);
				if (empleadoBuscado != null) {
					System.out.println(empleadoBuscado.toString());
				} else {
					System.out.println("ERROR. El DNI introducido no corresponde con ningun empleado");
				}
				break;
			}
			case 4: {
				System.out.println("-------MODIFICAR HORAS EXTRAS-------");
				System.out.println("Introduce el DNI del empleado que deseas modificar:");
				dniEmpleado = sc.nextLine();
				Empleado empleadoAModificar = miGestor.buscarPorDni(dniEmpleado);
				if (empleadoAModificar != null) {
					System.out.println("Introduce el nuevo número de horas extras: ");
					horasExtrasRealizadas = sc.nextInt();
					if (miGestor.modificarHorasExtra(dniEmpleado, horasExtrasRealizadas)) {
						System.out.println("Horas extras modificadas correctamente a: " + horasExtrasRealizadas);
					}
				} else {
					System.out.println("El DNI introducido no coincide con ningún empleado dado de alta");
				}

				break;
			}
			case 5: {
				porcentajeBonificacionValido = false;
				System.out.println("-------MODIFICAR BONIFICACIÓN-------");
				System.out.println("Introduce el DNI del empleado que deseas modificar el porcentaje de bonificación:");
				dniEmpleado = sc.nextLine();
				Empleado empleadoBuscado = miGestor.buscarPorDni(dniEmpleado);
				// Comprobación adicional para mejorar la experiencia del usuario, y que no
				// tenga que introducir valores para que después le de un error porque el DNI no
				// coincide con ningún empleado dado de alta
				if (empleadoBuscado != null) {
					while (!porcentajeBonificacionValido) {
						System.out.println("Introduce porcentaje de bonificación (0-30)");
						porcentajeBonificacion = sc.nextDouble();
						sc.nextLine();
						if (porcentajeBonificacion >= 0 && porcentajeBonificacion <= 30) {
							porcentajeBonificacionValido = true;
							if (miGestor.modificarBonificacion(dniEmpleado, porcentajeBonificacion)) {
								System.out.println("Bonificación de empleado modificada correctamente a: "
										+ porcentajeBonificacion);
							}
						} else {
							System.out.println("ERROR. Introduce un porcentaje válido");
						}
					}
				} else {
					System.out.println("ERROR. El DNI introducido no corresponde con ningun empleado");
				}
				break;
			}
			case 6: {
				System.out.println("-------MODIFICAR PRECIO DE HORA EXTRA-------");
				System.out.println("Introduce el nuevo importe de la hora extra (en euros): ");
				// Creación de variable importeHoraExtra para mejorar la legibilidad del código
				double importeHoraExtra = sc.nextDouble();
				sc.nextLine();
				Empleado.setPrecioHoraExtra(importeHoraExtra);
				System.out.println("Precio de la hora extra modificado correctamente a: " + importeHoraExtra);

				break;
			}
			case 7: {
				System.out.println("-------ELIMINAR EMPLEADO-------");
				System.out.println("Introduce el DNI del empleado que quieres eliminar: ");
				dniEmpleado = sc.nextLine();
				if (miGestor.eliminarPorDni(dniEmpleado)) {
					System.out.println("Empleado eliminado correctamente");
				} else {
					System.out.println("No se pudo eliminar a ningún empleado con el DNI introducido");
				}
				break;
			}
			case 8: {
				double gastoTotalBonificaciones = 0;
				System.out.println("-------VER ESTADÍSTICAS-------");
				System.out.println("Gasto total en bonificaciones: ");
				gastoTotalBonificaciones = miGestor.calcularGastoBonificaciones();
				System.out.println(gastoTotalBonificaciones + " €. ");
				System.out.println("Empleados con alto desempeño (superior al 15%):");
				miGestor.listarEmpleadosAltoDesempenio();
				break;
			}
			case 9: {
				System.out.println("----------------------------------------------------------");
				System.out.println("Saliendo del programa...");
				System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
				System.out.println("----------------------------------------------------------");

				break;
			}
			// Cierre parentesis switch
			}
			// Cierre parentesis do-while
		} while (opcionMenu != 9);

		// Cierro recurso Scanner
		sc.close();
	}

}
