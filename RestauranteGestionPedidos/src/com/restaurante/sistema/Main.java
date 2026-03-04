package com.restaurante.sistema;

import java.util.Scanner;
import com.restaurante.modelo.Pedido;

/*
 * Esta clase es la principal del sistema del restaurante.
 * Permite interactuar con el usuario a través de la consola,
 * registrar y atender pedidos, ver estadísticas y mostrar historial.
 */
public class Main {

    public static void main(String[] args) {

        // Scanner para leer datos del usuario
        Scanner sc = new Scanner(System.in);

        // Sistema principal que maneja los pedidos
        SistemaRestaurante sistema = new SistemaRestaurante();

        int opcion;

        // Bucle principal del menú
        do {
            System.out.println("\n=== SISTEMA RESTAURANTE ===");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Atender siguiente pedido");
            System.out.println("3. Ver siguiente pedido");
            System.out.println("4. Mostrar pedidos pendientes");
            System.out.println("5. Buscar pedido por número");
            System.out.println("6. Mostrar historial");
            System.out.println("7. Estadísticas");
            System.out.println("8. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Consumir el salto de línea

            try {
                switch (opcion) {

                    // Registrar un nuevo pedido
                    case 1:
                        System.out.print("Nombre cliente: ");
                        String nombre = sc.nextLine();

                        System.out.print("Descripción: ");
                        String desc = sc.nextLine();

                        System.out.print("Tipo (LLEVAR/URGENTE): ");
                        String tipo = sc.nextLine();

                        int numero = sistema.registrarPedido(nombre, desc, tipo);
                        System.out.println("Pedido registrado con número: " + numero);
                        break;

                    // Atender el siguiente pedido en la cola
                    case 2:
                        Pedido atendido = sistema.atenderPedido();
                        System.out.println(atendido);
                        break;

                    // Ver el siguiente pedido sin atenderlo
                    case 3:
                        System.out.println(sistema.verSiguientePedido());
                        break;

                    // Mostrar todos los pedidos pendientes
                    case 4:
                        sistema.mostrarPedidosPendientes();
                        break;

                    // Buscar un pedido por su número
                    case 5:
                        System.out.print("Número de pedido: ");
                        int num = sc.nextInt();
                        System.out.println(sistema.buscarPedido(num));
                        break;

                    // Mostrar historial de todos los pedidos
                    case 6:
                        sistema.mostrarHistorial();
                        break;

                    // Mostrar estadísticas del sistema
                    case 7:
                        sistema.mostrarEstadisticas();
                        break;

                    // Salir del sistema
                    case 8:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (Exception e) {
                // Captura cualquier error y lo muestra al usuario
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 8); // Se repite mientras no se elija salir

        sc.close(); // Cerrar el scanner al finalizar
    }
}