package com.pim.jrgs2526.pf03;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class AppTest {

    @ParameterizedTest
    @CsvSource({
        "6, 1", "5, 1", "10, 1",
        "2, -1", "0, -1", "4, -1"
    })
    public void testCalcularNotaParametrizado(int nota, int esperado) {
        App main = new App();
        Assertions.assertEquals(esperado, main.calcularNota(nota));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 11, 63, 100})
    public void testCalcularErrorParametrizado(int notaInvalida) {
        App main = new App();
        IllegalArgumentException ex = Assertions.assertThrows(
            IllegalArgumentException.class,
            () -> main.calcularNota(notaInvalida)
        );
        Assertions.assertEquals("Error al calcular la nota", ex.getMessage());
    }
}
