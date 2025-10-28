public class App {
    public static void main(String[] args) throws Exception {
        try {
            int num1 = Integer.parseInt(System.console().readLine("Por favor, introduzca un número: "));
            int num2 = Integer.parseInt(System.console().readLine("Introduzca otro número: "));

            int pares = 0;
            int impares = 0;

            int multiplicadorPar = 1;
            int multiplicadorimpar = 1;

            while (num1 != 0 || num2 != 0) {
                int digito = num2 % 10;

                if (digito % 2 == 0) {
                    pares = pares + digito * multiplicadorPar;
                    multiplicadorPar *= 10;
                } else {
                    impares = impares + digito * multiplicadorimpar;
                    multiplicadorimpar *= 10;
                }
                num2 /= 10;

                digito = num1 % 10;
                if (digito % 2 == 0) {
                    pares = pares + digito * multiplicadorPar;
                    multiplicadorPar *= 10;
                } else {
                    impares = impares + digito * multiplicadorimpar;
                    multiplicadorimpar *= 10;
                }
                num1 /= 10;

            }
            System.out.printf("El número formado por los dígitos pares es %d%n", pares);
            System.out.printf("El número formado por los dígitos impares es %d%n", impares);
        } catch (NumberFormatException e) {
            System.out.println("Número mal introducido.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }

    }
}