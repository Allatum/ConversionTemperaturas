public class main {
    public static void main(String[] args) {
        // Declaracion de Celsius
        double temperaturaCelsius = 30.5;

        // Formula: (Celsius * 1.8) + 32
        double temperaturaFahrenheit = (temperaturaCelsius * 1.8) + 32;

        // Resultado con decimales
        System.out.println("Temperatura en Fahrenheit (decimal): " + temperaturaFahrenheit);

        // Eliminamos los ddecimales
        int fahrenheitEntero = (int) temperaturaFahrenheit;

        // Resultado sin decimales
        System.out.println("Temperatura en Fahrenheit (entero): " + fahrenheitEntero);
    }
}