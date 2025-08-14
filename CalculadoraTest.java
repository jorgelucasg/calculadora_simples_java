import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    private Calculadora calc = new Calculadora();

    @Test
    void testSomar() {
        assertEquals(5, calc.somar(2, 3));
        assertEquals(0, calc.somar(-2, 2));
    }

    @Test
    void testSubtrair() {
        assertEquals(1, calc.subtrair(4, 3));
        assertEquals(-4, calc.subtrair(-2, 2));
    }

    @Test
    void testMultiplicar() {
        assertEquals(6, calc.multiplicar(2, 3));
        assertEquals(-4, calc.multiplicar(-2, 2));
        assertEquals(0, calc.multiplicar(0, 100));
    }

    @Test
    void testDividir() {
        assertEquals(2, calc.dividir(6, 3));
        assertEquals(-1, calc.dividir(-2, 2));
    }

    @Test
    void testDivisaoPorZero() {
        assertThrows(ArithmeticException.class, () -> calc.dividir(5, 0));
    }
}
