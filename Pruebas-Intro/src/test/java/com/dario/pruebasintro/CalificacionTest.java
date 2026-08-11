package com.dario.pruebasintro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class CalificacionTest {

    private final Calificacion calificacion = new Calificacion();

    // 1. Probar calcularPromedio()

    @Test
    public void testCalcularPromedio_Caso1() {
        // Casos: 15, 14, 16 -> Esperado: 15
        double resultado = calificacion.calcularPromedio(15, 14, 16);
        assertEquals(15.0, resultado, "El promedio de 15, 14 y 16 debe ser 15");
    }

    @Test
    public void testCalcularPromedio_Caso2() {
        // Casos: 10, 12, 14 -> Esperado: 12
        double resultado = calificacion.calcularPromedio(10, 12, 14);
        assertEquals(12.0, resultado, "El promedio de 10, 12 y 14 debe ser 12");
    }

    @Test
    public void testCalcularPromedio_Caso3() {
        // Casos: 20, 18, 16 -> Esperado: 18
        double resultado = calificacion.calcularPromedio(20, 18, 16);
        assertEquals(18.0, resultado, "El promedio de 20, 18 y 16 debe ser 18");
    }

    // 2. Probar estaAprobado()

    @Test
    public void testEstaAprobado_Promedio15() {
        // Promedio: 15 -> Esperado: true
        boolean resultado = calificacion.estaAprobado(15.0);
        assertTrue(resultado, "Con promedio 15 debe estar aprobado");
    }

    @Test
    public void testEstaAprobado_Promedio13_Limite() {
        // Promedio: 13 -> Esperado: true (Límite)
        boolean resultado = calificacion.estaAprobado(13.0);
        assertTrue(resultado, "Con promedio 13 (límite) debe estar aprobado");
    }

    @Test
    public void testEstaAprobado_Promedio12() {
        // Promedio: 12 -> Esperado: false
        boolean resultado = calificacion.estaAprobado(12.0);
        assertFalse(resultado, "Con promedio 12 no debe estar aprobado");
    }

    @Test
    public void testEstaAprobado_Promedio05() {
        // Promedio: 05 -> Esperado: false
        boolean resultado = calificacion.estaAprobado(5.0);
        assertFalse(resultado, "Con promedio 5 no debe estar aprobado");
    }

    // RETO DEL LABORATORIO: Octavo caso de prueba

    @Test
    public void testEstaAprobado_Promedio12_99_Justificacion() {
        boolean resultado = calificacion.estaAprobado(12.99);
        assertFalse(resultado, "Un promedio de 12.99 no es suficiente para aprobar, debe ser false.");
    }
}
