/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoraejemplo;

/**
 * Clase que implementa una calculadora básica con cuatro operaciones aritméticas.
 *
 * <p>Esta clase permite realizar operaciones de suma, resta,
 * multiplicación y división entre dos operandos numéricos.</p>
 *
 * @author Roberto Martín Casañas
 * @version 1.0
 * @since 1.0
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CalculadoraEjemplo {

    /** Primer operando de la operación */
    private double operando1;

    /** Segundo operando de la operación */
    private double operando2;

    /** Resultado de la operación realizada */
    private double resultado;

    /**
     * Constructor de la calculadora.
     *
     * @param operando1 El primer operando
     * @param operando2 El segundo operando
     */
    public CalculadoraEjemplo(double operando1, double operando2) {
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    /**
     * Realiza la suma de los dos operandos.
     *
     * @return El resultado de sumar operando1 y operando2
     */
    public double suma() {
        resultado = operando1 + operando2;
        return resultado;
    }

    /**
     * Realiza la resta de los dos operandos.
     *
     * @return El resultado de restar operando2 a operando1
     */
    public double resta() {
        resultado = operando1 - operando2;
        return resultado;
    }

    /**
     * Realiza la multiplicación de los dos operandos.
     *
     * @return El resultado de multiplicar operando1 por operando2
     */
    public double multiplicacion() {
        resultado = operando1 * operando2;
        return resultado;
    }

    /**
     * Realiza la división de los dos operandos.
     *
     * <p>Si el divisor es cero lanza una excepción para evitar
     * una división por cero.</p>
     *
     * @return El resultado de dividir operando1 entre operando2
     * @throws ArithmeticException Si operando2 es igual a cero
     */
    public double division() {
        if (operando2 == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        resultado = operando1 / operando2;
        return resultado;
    }

    /**
     * Método main que se utiliza para probar la clase CalculadoraEjemplo.
     *
     * <p>Crea objetos de la calculadora y prueba cada operación.</p>
     *
     * @param args Argumentos que no se utilizan en este caso
     */
    public static void main(String[] args) {
        CalculadoraEjemplo calc = new CalculadoraEjemplo(10, 5);

        System.out.println("Suma: "           + calc.suma());
        System.out.println("Resta: "          + calc.resta());
        System.out.println("Multiplicación: " + calc.multiplicacion());
        System.out.println("División: "       + calc.division());
        System.out.println("Otra Suma para probar el segundo commit: "           + calc.suma());

        // Prueba división por cero
        CalculadoraEjemplo calc2 = new CalculadoraEjemplo(8, 0);
        try {
            System.out.println("División por cero: " + calc2.division());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
