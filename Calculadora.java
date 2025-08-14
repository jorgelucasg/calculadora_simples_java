/**
 * Classe Calculadora que realiza operações matemáticas básicas.
 */
public class Calculadora {

    /**
     * Soma dois números.
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da soma
     */
    public double somar(double a, double b) {
        return a + b;
    }

    /**
     * Subtrai dois números.
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da subtração
     */
    public double subtrair(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dois números.
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da multiplicação
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide dois números.
     * @param a dividendo
     * @param b divisor
     * @return resultado da divisão
     * @throws ArithmeticException se o divisor for zero
     */
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida");
        }
        return a / b;
    }
}
