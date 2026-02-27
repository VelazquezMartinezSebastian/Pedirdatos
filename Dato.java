import java.util.Scanner;

public class Dato {

    private final Scanner sc;

    public Dato() {

        this.sc = new Scanner(System.in);

    }

    public String pedirCadena(String mensaje) {

        while (true) {

            System.out.println(mensaje + ": ");

            String cadenaTemporal = sc.nextLine().trim();

            if (!cadenaTemporal.isEmpty()) {

                return cadenaTemporal;

            }

            System.out.println("Error: el campo no puede estar vacío");

        }

    }

    public int pedirEntero(String mensaje, int min, int max) {

        while (true) {

            System.out.println(mensaje + ": ");

            String entrada = sc.nextLine().trim();

            if (entrada.matches("\\d+")) {

                int numero = Integer.parseInt(entrada);

                if (numero >= min && numero <= max) {

                    return numero;

                }

            }

            System.out.println("Error: ingresa un número válido entre " + min + " y " + max);

        }

    }

    public double pedirDecimal(String mensaje, double min, double max) {

        while (true) {

            System.out.println(mensaje + ": ");

            String entrada = sc.nextLine().trim();

            if (entrada.matches("\\d+(\\.\\d+)?")) {

                double numero = Double.parseDouble(entrada);

                if (numero >= min && numero <= max) {

                    return numero;

                }

            }

            System.out.println("Error: ingresa un número decimal válido entre " + min + " y " + max);

        }

    }

}