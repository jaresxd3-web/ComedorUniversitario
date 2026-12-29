
package comedoruniversitario;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Clase que contiene las pruebas unitarias del sistema de comedor.
 * Permite verificar la busqueda de estudiantes y la validacion
 * del registro de cupos.
 *
 * @author Jubal
 * @version 1.0
 */
public class PruebasComedor {

    /**
     * Comprueba que el sistema encuentre a un estudiante registrado.
     */
    @Test
    public void buscarEstudianteRegistrado() {

        SistemaComedor sistema = new SistemaComedor();

        assertNotNull(sistema.buscarEstudiante("2026141022"));
    }

    /**
     * Comprueba que la busqueda devuelva null cuando el estudiante
     * no se encuentra registrado.
     */
    @Test
    public void buscarEstudianteNoRegistrado() {

        SistemaComedor sistema = new SistemaComedor();

        assertNull(sistema.buscarEstudiante("9999999"));
    }

    /**
     * Comprueba que no se registre un cupo cuando el estudiante
     * no existe en el sistema.
     */
    @Test
    public void registrarCupoEstudianteInexistente() {

        SistemaComedor sistema = new SistemaComedor();

        int cantidadAntes = sistema.consumos.size();

        sistema.registrarCupo("9999999", "29/12/2026");

        assertEquals(cantidadAntes, sistema.consumos.size());
    }
}
