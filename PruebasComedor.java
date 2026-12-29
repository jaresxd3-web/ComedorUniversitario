package comedoruniversitario;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PruebasComedor {

    @Test
    public void buscarEstudianteRegistrado() {

        SistemaComedor sistema = new SistemaComedor();

        assertNotNull(sistema.buscarEstudiante("2026141022"));
    }

    @Test
    public void buscarEstudianteNoRegistrado() {

        SistemaComedor sistema = new SistemaComedor();

        assertNull(sistema.buscarEstudiante("9999999"));
    }

    @Test
    public void registrarCupoEstudianteInexistente() {

        SistemaComedor sistema = new SistemaComedor();

        int cantidadAntes = sistema.consumos.size();

        sistema.registrarCupo("9999999", "29/12/2026");

        assertEquals(cantidadAntes, sistema.consumos.size());
    }
}