
package comedoruniversitario;

import java.util.Scanner;

/**
 * Clase principal del sistema de control del comedor universitario.
 * Presenta el menu de opciones y permite interactuar con el usuario.
 *
 * @author Jubal
 * @version 1.0
 */
public class Principal {

    /**
     * Metodo principal que inicia la ejecucion del programa.
     * Permite registrar, mostrar y buscar estudiantes, además de
     * controlar los cupos diarios del comedor.
     *
     * @param args argumentos recibidos desde la linea de comandos
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        SistemaComedor sistema = new SistemaComedor();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE CONTROL DE COMEDOR =====");

            System.out.println("1. Registrar estudiante");

            System.out.println("2. Mostrar estudiantes");

            System.out.println("3. Buscar estudiante");

            System.out.println("4. Registrar que saco cupo");

            System.out.println("5. Mostrar control de cupos");

            System.out.println("0. Salir");

            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {

                case 1:

                    System.out.print("Codigo: ");

                    String codigo = teclado.nextLine();

                    System.out.print("Nombre: ");

                    String nombre = teclado.nextLine();

                    System.out.print("Carrera: ");

                    String carrera = teclado.nextLine();

                    sistema.registrarEstudiante(codigo, nombre, carrera);

                    break;

                case 2:

                    sistema.mostrarEstudiantes();

                    break;

                case 3:

                    System.out.print("Codigo del estudiante: ");

                    codigo = teclado.nextLine();

                    String estudiante = sistema.buscarEstudiante(codigo);

                    if (estudiante != null) {

                        System.out.println("Encontrado: " + estudiante.replace(";", " | "));

                    } else {

                        System.out.println("Estudiante no encontrado.");

                    }

                    break;

                case 4:

                    System.out.print("Codigo del estudiante: ");

                    codigo = teclado.nextLine();

                    System.out.print("Fecha (dd/mm/aaaa): ");

                    String fecha = teclado.nextLine();

                    sistema.registrarCupo(codigo, fecha);

                    break;

                case 5:

                    System.out.print("Ingrese la fecha (dd/mm/aaaa): ");

                    fecha = teclado.nextLine();

                    sistema.mostrarControlCupos(fecha);

                    break;

                case 0:

                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opcion no valida.");

            }

        } while (opcion != 0);

        teclado.close();

    }

}
