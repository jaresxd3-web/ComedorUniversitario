
package comedoruniversitario;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

/**
 * Clase encargada de administrar el sistema de control del comedor
 * universitario, incluyendo estudiantes y registros diarios de cupos.
 *
 * @author Jubal
 * @version 1.0
 */
public class SistemaComedor {

    ArrayList<String> estudiantes = new ArrayList<>();
    ArrayList<String> consumos = new ArrayList<>();

    /**
     * Constructor de la clase.
     * Carga los datos almacenados en los archivos de texto.
     */
    public SistemaComedor() {
        cargarDatos();
    }

    /**
     * Registra un nuevo estudiante en el sistema.
     * Evita que se registren estudiantes con códigos duplicados.
     *
     * @param codigo código de identificación del estudiante
     * @param nombre nombre completo del estudiante
     * @param carrera carrera profesional del estudiante
     */
    public void registrarEstudiante(String codigo, String nombre, String carrera) {

        if (buscarEstudiante(codigo) != null) {
            System.out.println("El estudiante ya existe.");
            return;
        }

        estudiantes.add(codigo + ";" + nombre + ";" + carrera);
        guardarDatos("estudiantes.txt", estudiantes);

        System.out.println("Estudiante registrado correctamente.");
    }

    /**
     * Muestra la lista de todos los estudiantes registrados.
     */
    public void mostrarEstudiantes() {

        System.out.println("\n--- LISTA DE ESTUDIANTES ---");

        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        for (String estudiante : estudiantes) {
            System.out.println(estudiante.replace(";", " | "));
        }
    }

    /**
     * Busca un estudiante utilizando su código de identificación.
     *
     * @param codigo código del estudiante que se desea buscar
     * @return información del estudiante si existe, o null si no se encuentra
     */
    public String buscarEstudiante(String codigo) {

        for (String estudiante : estudiantes) {

            String[] datos = estudiante.split(";");

            if (datos[0].equals(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    /**
     * Registra el cupo diario de un estudiante.
     * Comprueba que el estudiante exista y que no tenga otro cupo
     * registrado para la misma fecha.
     *
     * @param codigo código de identificación del estudiante
     * @param fecha fecha en la que se registra el cupo
     */
    public void registrarCupo(String codigo, String fecha) {

        if (buscarEstudiante(codigo) == null) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        for (String consumo : consumos) {

            String[] datos = consumo.split(";");

            if (datos[0].equals(codigo) && datos[1].equals(fecha)) {
                System.out.println("El estudiante ya saco cupo ese dia.");
                return;
            }
        }

        consumos.add(codigo + ";" + fecha);
        guardarDatos("consumos.txt", consumos);

        System.out.println("Cupo registrado correctamente.");
    }

    /**
     * Muestra el control diario de cupos.
     * Clasifica a los estudiantes según tengan o no cupo en la fecha indicada
     * y presenta un resumen de las cantidades.
     *
     * @param fecha fecha que se desea consultar
     */
    public void mostrarControlCupos(String fecha) {

        int conCupo = 0;
        int sinCupo = 0;

        System.out.println("\n========== CONTROL DE CUPOS ==========");
        System.out.println("Fecha: " + fecha);

        System.out.println("\n--- ESTUDIANTES CON CUPO ---");

        for (String estudiante : estudiantes) {

            String[] datos = estudiante.split(";");
            boolean tieneCupo = false;

            for (String consumo : consumos) {

                String[] registro = consumo.split(";");

                if (registro[0].equals(datos[0]) && registro[1].equals(fecha)) {
                    tieneCupo = true;
                    break;
                }
            }

            if (tieneCupo) {
                System.out.println(datos[0] + " - " + datos[1]);
                conCupo++;
            }
        }

        if (conCupo == 0) {
            System.out.println("Ningun estudiante ha sacado cupo.");
        }

        System.out.println("\n--- ESTUDIANTES SIN CUPO ---");

        for (String estudiante : estudiantes) {

            String[] datos = estudiante.split(";");
            boolean tieneCupo = false;

            for (String consumo : consumos) {

                String[] registro = consumo.split(";");

                if (registro[0].equals(datos[0]) && registro[1].equals(fecha)) {
                    tieneCupo = true;
                    break;
                }
            }

            if (!tieneCupo) {
                System.out.println(datos[0] + " - " + datos[1]);
                sinCupo++;
            }
        }

        if (sinCupo == 0) {
            System.out.println("Todos los estudiantes tienen cupo.");
        }

        System.out.println("\n========== RESUMEN ==========");
        System.out.println("Total de estudiantes: " + estudiantes.size());
        System.out.println("Con cupo: " + conCupo);
        System.out.println("Sin cupo: " + sinCupo);
    }

    /**
     * Guarda una lista de registros en un archivo de texto.
     * Si el archivo ya existe, actualiza su contenido.
     *
     * @param nombreArchivo nombre del archivo donde se guardarán los datos
     * @param lista lista de registros que se desea almacenar
     */
    public void guardarDatos(String nombreArchivo, ArrayList<String> lista) {

        File carpeta = new File("datos");
        carpeta.mkdir();

        try (FileWriter escritor = new FileWriter("datos/" + nombreArchivo)) {

            for (String dato : lista) {
                escritor.write(dato + "\n");
            }

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Lee los registros almacenados en un archivo de texto.
     *
     * @param nombreArchivo nombre del archivo que se desea leer
     * @return lista con los registros encontrados en el archivo
     */
    public ArrayList<String> leerArchivo(String nombreArchivo) {

        ArrayList<String> lista = new ArrayList<>();
        File archivo = new File("datos/" + nombreArchivo);

        if (!archivo.exists()) {
            return lista;
        }

        try (FileReader lector = new FileReader(archivo)) {

            int caracter;
            String linea = "";

            while ((caracter = lector.read()) != -1) {

                if (caracter == '\n') {

                    if (!linea.trim().isEmpty()) {
                        lista.add(linea.trim());
                    }

                    linea = "";

                } else if (caracter != '\r') {
                    linea += (char) caracter;
                }
            }

            if (!linea.trim().isEmpty()) {
                lista.add(linea.trim());
            }

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Carga los estudiantes y los registros de cupos desde los archivos.
     * También adapta los registros antiguos de consumos al formato actual.
     */
    public void cargarDatos() {

        estudiantes = leerArchivo("estudiantes.txt");
        consumos = leerArchivo("consumos.txt");

        for (int i = 0; i < consumos.size(); i++) {

            String[] datos = consumos.get(i).split(";");

            if (datos.length == 3) {
                consumos.set(i, datos[0] + ";" + datos[2]);
            }
        }

        guardarDatos("consumos.txt", consumos);
    }
}
