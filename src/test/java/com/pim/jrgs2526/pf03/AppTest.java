package com.pim.jrgs2526.pf03;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit test for simple App.
 */
public class AppTest {
    @ParameterizedTest  //Automatizacion de parametros para el test, asi me hace varios test a la ves
    @ValueSource(ints = {5, 6, 7, 8, 9, 10}) //Solo los valores que aprueban la nota
    public void testCalcularAprobado(int note) {
        App main = new App();
        int resultado = main.calcularNota(note);
        Assertions.assertEquals(1, resultado);
    }

    @ParameterizedTest //Automatizacion de parametros para el test, asi me hace varios test a la ves
    @ValueSource(ints = {0,1,2,3,4}) //Solo los valores que suspenden
    public void testCalcularSuspenso(int note) {
        App main = new App();
        int resultado = main.calcularNota(note);
        Assertions.assertEquals(-1, resultado);
    }

    @ParameterizedTest
    @ValueSource(ints = {-12, 11, 63, 77, 99, -115}) //Automatizamos nuevamente el Test con varios valores
    public void testCalcularError(int note) {
        App main = new App();

        IllegalArgumentException e = Assertions.assertThrows( //Utilizamos una captura de errores mas especifica
                IllegalArgumentException.class,
                () -> main.calcularNota(note));

        Assertions.assertEquals("Error al calcular la nota", e.getMessage());
    }
}
