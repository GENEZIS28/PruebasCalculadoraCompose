package ni.edu.uam.pruebascalculadoracompose

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    @Test
    fun verificarSuma() {
        val calculadora = Calculadora()

        val resultado = calculadora.sumar(5, 3)

        assertEquals(8, resultado)
    }

    @Test
    fun verificarResta() {
        val calculadora = Calculadora()

        val resultado = calculadora.restar(10, 4)

        assertEquals(6, resultado)
    }

    @Test
    fun verificarMultiplicacion() {
        val calculadora = Calculadora()

        val resultado = calculadora.multiplicar(5, 3)

        assertEquals(15, resultado)
    }

    @Test
    fun verificarDivision() {
        val calculadora = Calculadora()

        val resultado = calculadora.dividir(10, 2)

        assertEquals(5, resultado)
    }

    @Test
    fun verificarNumerosNegativos() {
        val calculadora = Calculadora()

        val resultado = calculadora.sumar(-5, -3)

        assertEquals(-8, resultado)
    }
    @Test
    fun pruebaQueFallaIntencionalmente() {
        val calculadora = Calculadora()

        val resultado = calculadora.sumar(5, 3)

        assertEquals(8, resultado)
    }
}