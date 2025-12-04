package conversor;

import com.google.gson.JsonObject;
import java.util.Scanner;

public class ConversorApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("******************************");
            System.out.println(" Sea bienvenido/a al Conversor de Moneda ");
            System.out.println("******************************");
            System.out.println("1) Dólar ==> Peso argentino");
            System.out.println("2) Peso argentino ==> Dólar");
            System.out.println("3) Dólar ==> Real brasileño");
            System.out.println("4) Real brasileño ==> Dólar");
            System.out.println("5) Dólar ==> Peso colombiano");
            System.out.println("6) Peso colombiano ==> Dólar");
            System.out.println("7) Salir");
            System.out.println("******************************");
            System.out.print("Elija una opción válida: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> convertir("USD", "ARS");
                case 2 -> convertir("ARS", "USD");
                case 3 -> convertir("USD", "BRL");
                case 4 -> convertir("BRL", "USD");
                case 5 -> convertir("USD", "COP");
                case 6 -> convertir("COP", "USD");
                case 7 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 7);
    }

    private static void convertir(String base, String objetivo) {
        JsonObject json = ApiClient.obtenerTasas(base);

        if (json == null) {
            System.out.println("No se pudo obtener la tasa de conversión.");
            return;
        }

        double rate = json.getAsJsonObject("conversion_rates")
                .get(objetivo).getAsDouble();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el monto a convertir: ");
        double cantidad = scanner.nextDouble();

        double resultado = cantidad * rate;

        System.out.println("Tasa actual " + base + " → " + objetivo + ": " + rate);
        System.out.println("Resultado: " + resultado);
    }
}
