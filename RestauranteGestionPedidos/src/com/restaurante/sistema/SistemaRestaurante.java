package com.restaurante.sistema;

import com.restaurante.modelo.Pedido;
import com.restaurante.estructuras.*;

/*
 * Esta clase maneja todo el sistema de pedidos del restaurante.
 * Se encarga de registrar pedidos, atenderlos, mostrar pendientes,
 * buscar pedidos, mostrar historial y estadísticas.
 */
public class SistemaRestaurante {

    // ======================
    // ATRIBUTOS
    // ======================

    // Lista que almacena todos los pedidos (historial completo)
    private ListaEnlazada<Pedido> historial;

    // Pila que guarda los pedidos urgentes (LIFO)
    private Pila<Pedido> urgentes;

    // Cola que guarda los pedidos para llevar (FIFO)
    private Cola<Pedido> llevar;

    // ======================
    // CONSTRUCTOR
    // ======================

    /*
     * Inicializa las estructuras de datos
     */
    public SistemaRestaurante() {
        historial = new ListaEnlazada<>();
        urgentes = new Pila<>();
        llevar = new Cola<>();
    }

    // ======================
    // MÉTODOS PRINCIPALES
    // ======================

    /*
     * Registra un nuevo pedido con nombre, descripción y tipo
     * Lo agrega al historial y a la estructura correspondiente
     * Retorna el número único del pedido
     */
    public int registrarPedido(String nombre, String descripcion, String tipo) {

        Pedido nuevo = new Pedido(nombre, descripcion, tipo);

        historial.agregar(nuevo);

        if (tipo.equalsIgnoreCase("URGENTE")) {
            urgentes.insertar(nuevo);
        } else {
            llevar.insertar(nuevo);
        }

        return nuevo.getNumeroPedido();
    }

    /*
     * Atiende el siguiente pedido disponible
     * Prioriza los urgentes sobre los de llevar
     * Cambia el estado del pedido a "COMPLETADO"
     */
    public Pedido atenderPedido() {

        if (!urgentes.estaVacia()) {
            Pedido p = urgentes.eliminar();
            p.setEstado("COMPLETADO");
            return p;
        }

        if (!llevar.estaVacia()) {
            Pedido p = llevar.eliminar();
            p.setEstado("COMPLETADO");
            return p;
        }

        throw new RuntimeException("No hay pedidos pendientes.");
    }

    /*
     * Consulta el siguiente pedido a atender sin eliminarlo
     */
    public Pedido verSiguientePedido() {

        if (!urgentes.estaVacia()) {
            return urgentes.consultar();
        }

        if (!llevar.estaVacia()) {
            return llevar.consultar();
        }

        throw new RuntimeException("No hay pedidos pendientes.");
    }

    /*
     * Muestra todos los pedidos pendientes, separados por urgentes y llevar
     */
    public void mostrarPedidosPendientes() {

        System.out.println("=== URGENTES ===");
        urgentes.mostrar();
        System.out.println("Cantidad: " + urgentes.tamaño());

        System.out.println("\n=== LLEVAR ===");
        llevar.mostrar();
        System.out.println("Cantidad: " + llevar.tamaño());
    }

    /*
     * Busca un pedido por su número en el historial
     * Lanza excepción si no lo encuentra
     */
    public Pedido buscarPedido(int numero) {
        Pedido p = historial.buscarPorNumero(numero);

        if (p == null) {
            throw new RuntimeException("Pedido no encontrado.");
        }

        return p;
    }

    /*
     * Muestra todo el historial de pedidos
     */
    public void mostrarHistorial() {
        historial.mostrar();
    }

    /*
     * Calcula y muestra estadísticas:
     * total de pedidos, pendientes urgentes, pendientes llevar y completados
     */
    public void mostrarEstadisticas() {

        int total = historial.tamaño();
        int urgentesPendientes = urgentes.tamaño();
        int llevarPendientes = llevar.tamaño();
        int completados = 0;

        Nodo<Pedido> actual = historial.getCabeza();

        while (actual != null) {
            Pedido p = actual.getDato();

            if (p.getEstado().equalsIgnoreCase("COMPLETADO")) {
                completados++;
            }

            actual = actual.getSiguiente();
        }

        System.out.println("=== ESTADÍSTICAS ===");
        System.out.println("Total pedidos: " + total);
        System.out.println("Urgentes pendientes: " + urgentesPendientes);
        System.out.println("Llevar pendientes: " + llevarPendientes);
        System.out.println("Completados: " + completados);
    }
}