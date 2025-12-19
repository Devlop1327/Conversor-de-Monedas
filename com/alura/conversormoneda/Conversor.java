package com.alura.conversormoneda;

import java.util.Scanner;

public class Conversor {
    private static final String API_KEY = "f21977d0c865a18bb82e057e"; // Replace with your API key

    public static void eleccionUserMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Sea bienvenido/a al Conversor de Moneda");
            System.out.println("1. Dólar a Peso argentino");
            System.out.println("2. Dólar a Boliviano");
            System.out.println("3. Dólar a Real brasileño");
            System.out.println("4. Dólar a Peso chileno");
            System.out.println("5. Dólar a Peso colombiano");
            System.out.println("6. Salir");
            System.out.print("Elija una opción válida: ");
            int opcion = scanner.nextInt();
            if (opcion == 6) break;
            System.out.print("Ingrese el valor que desea convertir: ");
            double cantidad = scanner.nextDouble();
            String from = "USD";
            String to = "";
            switch (opcion) {
                case 1: to = "ARS"; break;
                case 2: to = "BOB"; break;
                case 3: to = "BRL"; break;
                case 4: to = "CLP"; break;
                case 5: to = "COP"; break;
                default: System.out.println("Opción inválida"); continue;
            }
            try {
                String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + from + "/" + to;
                double tasa = ConversorApp.obtenerTasa(url);
                double resultado = cantidad * tasa;
                System.out.println("El valor convertido es: " + resultado + " " + to);
            } catch (Exception e) {
                System.out.println("Error al obtener la tasa: " + e.getMessage());
            }
        }
        scanner.close();
    }
}