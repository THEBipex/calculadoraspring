package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {

    CalculadoraService calculadoraService;

    @BeforeEach
    void setUp() {
        calculadoraService = new CalculadoraService();
    }

    @Test
    void calcularSumaOK() {
        double resultado = calculadoraService.calcular("+", 1, 2);
        assertEquals(3,resultado);
    }

    @Test
    void calcularRestaOK() {
        double resta = calculadoraService.calcular("-",20, 10);
        assertEquals(10,resta);
    }

    @Test
    void calcularMultiOK() {
        double multi = calculadoraService.calcular("*",2, 2);
        assertEquals(4,multi);
    }

    @Test
    void calcularDiviOK() {
        double divi = calculadoraService.calcular("/",9, 3);
        assertEquals(3,divi);
    }

    @Test
    void calcularDiviNOK() {
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            calculadoraService.calcular("/",9, 0);
        });
        assertEquals("can't divide by zero", ex.getMessage());
    }

    @Test
    void calcularInvalid() {
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            calculadoraService.calcular("!",0, 0);
        });
        assertEquals("Invalid operation",ex.getMessage());
    }

}