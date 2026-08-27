package com.edu.unifef.calculadora;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {
    @Test
    void deveSomarDoisNumeros(){

        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.somar(10,20);

        assertEquals(30, resultado);
    }

    @Test
    void deveSubtrairDoisNumeros(){
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.subtrair(20, 10);

        assertEquals(10, resultado);
    }

    @Test
    void deveMultiplicarDoisNumeros(){
        Calculadora calculadora = new Calculadora();

        Double resultado = calculadora.multiplicar(5.0, 8.0);

        assertEquals(40.0, resultado);
    }

    @Test
    void deveDividirDoisNumeros(){
        Calculadora calculadora = new Calculadora();

        Double resultado = calculadora.dividir(20.0, 5.0);

        assertEquals(4.0, resultado);
    }

}
