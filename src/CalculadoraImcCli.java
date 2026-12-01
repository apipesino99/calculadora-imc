import java.util.Scanner;

public class CalculadoraImcCli {

    private final Scanner scanner = new Scanner(System.in);
    private final CalculadoraImc calculadora = new CalculadoraImc();

    public void iniciar() {

        int opcion = 0;

        do {

            mostrarMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("Ingrese un numero valido.");
                scanner.next();
                continue;
            }

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    ejecutarCalculoImc();
                    break;

                case 2:
                    ejecutarClasificacionImc();
                    break;

                case 3:
                    ejecutarPesoMinimo();
                    break;

                case 4:
                    ejecutarPesoMaximo();
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el programa.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 5);

        scanner.close();
    }

    // Funcionalidad 1 - Andres
    private void ejecutarCalculoImc() {

        System.out.print("Ingrese su peso en kilogramos: ");
        double peso = scanner.nextDouble();

        System.out.print("Ingrese su estatura en metros: ");
        double estatura = scanner.nextDouble();

        if (peso <= 0 || estatura <= 0) {
            System.out.println("El peso y la estatura deben ser positivos.");
            return;
        }

        double imc = calculadora.calcularImc(peso, estatura);

        System.out.printf("Su IMC es: %.2f%n", imc);
    }

    // Funcionalidad 2 - Darelt
    private void ejecutarClasificacionImc() {

        System.out.print("Ingrese su IMC: ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Ingrese un valor numerico valido.");
            scanner.next();
            return;
        }

        double imc = scanner.nextDouble();

        if (!Double.isFinite(imc) || imc <= 0) {
            System.out.println("El IMC debe ser positivo y finito.");
            return;
        }

        String clasificacion = calculadora.clasificarImc(imc);

        System.out.println("Clasificacion: " + clasificacion);
    }

    // Funcionalidad 3 - Shaday
    private void ejecutarPesoMinimo() {

        System.out.print("Ingrese su estatura en metros: ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Ingrese un valor numerico valido.");
            scanner.next();
            return;
        }

        double estatura = scanner.nextDouble();

        if (!Double.isFinite(estatura) || estatura <= 0) {
            System.out.println("La estatura debe ser positiva y finita.");
            return;
        }

        double pesoMinimo = calculadora.calcularPesoMinimo(estatura);

        System.out.printf(
            "Peso minimo recomendado: %.2f kg%n", pesoMinimo
        );
    }

    // Funcionalidad 4 - Andres
    private void ejecutarPesoMaximo() {

        System.out.print("Ingrese su estatura en metros: ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Ingrese un valor numerico valido.");
            scanner.next();
            return;
        }

        double estatura = scanner.nextDouble();

        if (!Double.isFinite(estatura) || estatura <= 0) {
            System.out.println("La estatura debe ser positiva y finita.");
            return;
        }

        double pesoMaximo = calculadora.calcularPesoMaximo(estatura);

        System.out.printf(
            "Peso maximo recomendado: %.2f kg%n", pesoMaximo
        );
    }

    private void mostrarMenu() {

        System.out.println();
        System.out.println("=== Calculadora de IMC ===");
        System.out.println("1. Calcular IMC");
        System.out.println("2. Clasificar IMC");
        System.out.println("3. Calcular peso minimo recomendado");
        System.out.println("4. Calcular peso maximo recomendado");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }
}