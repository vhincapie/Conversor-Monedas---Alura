package exchange;

import java.util.Scanner;

public class CurrencyConverterApp {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ExchangeResponse datosCambio = CurrencyService.obtenerTasas();

        int opcionSeleccionada;

        do {
            imprimirMenu();
            opcionSeleccionada = teclado.nextInt();

            switch (opcionSeleccionada) {
                case 1 -> ejecutarConversion(teclado, datosCambio, "USD", "PEN");
                case 2 -> ejecutarConversion(teclado, datosCambio, "PEN", "USD");
                case 3 -> ejecutarConversion(teclado, datosCambio, "USD", "ARS");
                case 4 -> ejecutarConversion(teclado, datosCambio, "ARS", "USD");
                case 5 -> ejecutarConversion(teclado, datosCambio, "USD", "BRL");
                case 6 -> ejecutarConversion(teclado, datosCambio, "BRL", "USD");
                case 7 -> ejecutarConversion(teclado, datosCambio, "USD", "EUR");
                case 8 -> ejecutarConversion(teclado, datosCambio, "EUR", "USD");
                case 9 -> ejecutarConversion(teclado, datosCambio, "USD", "COP");
                case 10 -> ejecutarConversion(teclado, datosCambio, "COP", "USD");
                case 11 -> System.out.println("Gracias por usar el conversor de monedas");
                default -> System.out.println("Opción incorrecta");
            }

        } while (opcionSeleccionada != 7);

        teclado.close();
    }

    public static void ejecutarConversion(Scanner teclado, ExchangeResponse datosCambio, String monedaInicial, String monedaFinal) {

        System.out.print("Ingrese la cantidad a convertir: ");
        double valorIngresado = teclado.nextDouble();

        double tipoCambio;

        if ("USD".equals(monedaInicial)) {
            tipoCambio = datosCambio.tasasCambio().get(monedaFinal);
        } else {
            tipoCambio = 1 / datosCambio.tasasCambio().get(monedaInicial);
        }

        double montoConvertido = valorIngresado * tipoCambio;

        System.out.printf("Monto convertido: %.2f %s%n", montoConvertido, monedaFinal);
    }

    public static void imprimirMenu() {

        String contenidoMenu = """
            **************************************************************
            Sistema de Conversión de Divisas
            1) Dólar estadounidense => Sol peruano
            2) Sol peruano => Dólar estadounidense
            3) Dólar estadounidense => Peso argentino
            4) Peso argentino => Dólar estadounidense
            5) Dólar estadounidense => Real brasileño
            6) Real brasileño => Dólar estadounidense
            7) Dólar estadounidense => Euro
            8) Euro => Dólar estadounidense
            9) Dólar estadounidense => Peso colombiano
            10) Peso colombiano => Dólar estadounidense
            11) Salir
            Seleccione una opción válida:
            **************************************************************
            """;

        System.out.println(contenidoMenu);
    }
}