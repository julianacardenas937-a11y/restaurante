package com.restaurante.estructuras;

/*
 * Esta clase implementa una cola genérica usando nodos enlazados.
 * Una cola sigue la lógica FIFO (primero en entrar, primero en salir).
 */
public class Cola<T> implements IEstructuraLineal<T> {

    // ======================
    // ATRIBUTOS
    // ======================

    // Nodo que representa el frente de la cola
    private Nodo<T> frente;

    // Nodo que representa el fin de la cola
    private Nodo<T> fin;

    // ======================
    // CONSTRUCTOR
    // ======================

    /*
     * Constructor de la cola
     * Inicializa frente y fin en null porque la cola empieza vacía
     */
    public Cola() {
        frente = null;
        fin = null;
    }

    // ======================
    // MÉTODOS DE LA INTERFAZ
    // ======================

    /*
     * Inserta un dato al final de la cola
     */
    @Override
    public void insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            // El nodo actual del fin apunta al nuevo nodo
            fin.setSiguiente(nuevo);
            // Actualizamos fin al nuevo nodo
            fin = nuevo;
        }
    }

    /*
     * Elimina y devuelve el dato del frente de la cola
     * Lanza una excepción si la cola está vacía
     */
    @Override
    public T eliminar() {
        if (estaVacia()) {
            throw new RuntimeException("La cola está vacía.");
        }

        T dato = frente.getDato();
        // El frente pasa a ser el siguiente nodo
        frente = frente.getSiguiente();

        // Si la cola queda vacía, actualizamos fin a null
        if (frente == null) {
            fin = null;
        }

        return dato;
    }

    /*
     * Devuelve el dato del frente sin eliminarlo
     * Lanza una excepción si la cola está vacía
     */
    @Override
    public T consultar() {
        if (estaVacia()) {
            throw new RuntimeException("La cola está vacía.");
        }

        return frente.getDato();
    }

    /*
     * Verifica si la cola está vacía
     */
    @Override
    public boolean estaVacia() {
        return frente == null;
    }

    // ======================
    // MÉTODOS ADICIONALES
    // ======================

    /*
     * Muestra todos los elementos de la cola desde el frente hasta el fin
     */
    public void mostrar() {
        Nodo<T> actual = frente;

        while (actual != null) {
            System.out.println(actual.getDato());
            System.out.println("----------------------");
            actual = actual.getSiguiente();
        }
    }

    /*
     * Retorna la cantidad de elementos en la cola
     */
    public int tamaño() {
        int contador = 0;
        Nodo<T> actual = frente;

        while (actual != null) {
            contador++;
            actual = actual.getSiguiente();
        }

        return contador;
    }
}