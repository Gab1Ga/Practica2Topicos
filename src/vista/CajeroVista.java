package vista;

import controlador.Cajero;
import java.util.Scanner;

public class CajeroVista {
    private Scanner scanner = new Scanner(System.in);
    private Cajero controlador = new Cajero();

    public void iniciar() {
        if (login()) {
            menuPrincipal();
        }
    }
    private boolean login() {
        int intentos = 0;
        while (intentos < 3) {
            System.out.print("Ingrese su PIN: ");
            if (controlador.autenticar(scanner.nextLine())) return true;
            System.out.println("PIN incorrecto.");
            intentos++;
        }
        System.out.println("Demasiados intentos.");
        return false;
    }
    private void menuPrincipal() {
        System.out.println("Bienvenido, " + controlador.getUsuarioSesion().getNombre());
        boolean salir = false;
        while (!salir) {
            System.out.println("\n1. Ver saldo\n2. Retirar\n3. Depositar\n4. Salir");
            int op = scanner.nextInt();
            switch (op) {
                case 1 -> System.out.println("Saldo: $" + controlador.getUsuarioSesion().getSaldo());
                case 2 -> {
                    System.out.print("Cantidad: ");
                    if (controlador.retirar(scanner.nextDouble())) System.out.println("Éxito");
                    else System.out.println("Fondos insuficientes");
                }
                case 3 -> {
                    System.out.print("Cantidad: ");
                    controlador.depositar(scanner.nextDouble());
                    System.out.println("Depósito realizado");
                }
                case 4 -> salir = true;
            }
        }
    }
}