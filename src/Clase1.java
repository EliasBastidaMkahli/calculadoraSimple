/**
 * Clase Calculadora donde se realiza una suma y una multiplicación, y se muestra el resultado
 * @author Elias Bastida MKahli
 * @version 1.0
 */

class Calculadora {

    private int numero1;
    private int numero2;

    public Calculadora(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public static void main(String[] args) {

        Calculadora calc = new Calculadora(10,20);

        calc.setNumero1(10);
        calc.setNumero2(20);

        int a = calc.getNumero1();
        int b = calc.getNumero2();

        int resultado = suma(calc.getNumero1(), calc.getNumero2());

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = a * b;
        System.out.println("Multiplicación: " + multiplicacion);
    }

    /**
     * Es la suma de dos numeros
     * @param a {int} Uno de los numeros
     * @param b {int} otro de los numeros
     * @return {int} la suma de los dos numeros
     */
    public static int suma(int a, int b) {
        return a + b;
    }

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
}