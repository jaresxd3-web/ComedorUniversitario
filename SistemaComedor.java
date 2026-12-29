
package comedoruniversitario;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class SistemaComedor {

    ArrayList<String> estudiantes = new ArrayList<>();
    ArrayList<String> consumos = new ArrayList<>();

    public SistemaComedor() {
        cargarDatos();
    }

    // REGISTRAR ESTUDIANTE
    public void registrarEstudiante(String codigo, String nombre, String carrera) {

        if (buscarEstudiante(codigo) != null) {
            System.out.println("El estudiante ya existe.");
            return;
        }

        estudiantes.add(codigo + ";" + nombre + ";" + carrera);
        guardarDatos("estudiantes.txt", estudiantes);

        System.out.println("Estudiante registrado correctamente.");
    }

    // MOSTRAR ESTUDIANTES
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

    // BUSCAR ESTUDIANTE
    public String buscarEstudiante(String codigo) {

        for (String estudiante : estudiantes) {

            String[] datos = estudiante.split(";");

            if (datos[0].equals(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    // REGISTRAR CUPO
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

    // MOSTRAR CONTROL DE CUPOS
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

    // GUARDAR DATOS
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

    // LEER ARCHIVOS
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

    // CARGAR DATOS
    public void cargarDatos() {

        estudiantes = leerArchivo("estudiantes.txt");
        consumos = leerArchivo("consumos.txt");

        // Adaptar registros antiguos
        for (int i = 0; i < consumos.size(); i++) {

            String[] datos = consumos.get(i).split(";");

            if (datos.length == 3) {
                consumos.set(i, datos[0] + ";" + datos[2]);
            }
        }

        guardarDatos("consumos.txt", consumos);
    }
}
