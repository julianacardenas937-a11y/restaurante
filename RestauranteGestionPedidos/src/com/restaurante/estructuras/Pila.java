package com.restaurante.estructuras;

/*
 * Esta clase implementa una pila genérica usando nodos enlazados.
 * Una pila sigue la lógica LIFO (último en entrar, primero en salir).
 */
public class Pila<T> implements IEstructuraLineal<T> {

    // Nodo que representa la cima de la pila
    private Nodo<T> cima;

    /*
     * Constructor de la pila
     * Inicializa la cima en null porque la pila empieza vacía
     */
    public Pila() {
        cima = null;
    }

    // ======================
    // MÉTODOS DE LA INTERFAZ
    // ======================

    /*
     * Inserta un dato en la pila
     * Siempre se agrega en la cima
     */
    @Override
    public void insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        // El nuevo nodo apunta al nodo que estaba en la cima
        nuevo.setSiguiente(cima);
        // Ahora la cima es el nuevo nodo
        cima = nuevo;
    }

    /*
     * Elimina y devuelve el dato de la cima
     * Lanza una excepción si la pila está vacía
     */
    @Override
    public T eliminar() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía.");
        }

        T dato = cima.getDato();
        // La cima pasa a ser el siguiente nodo
        cima = cima.getSiguiente();
        return dato;
    }

    /*
     * Devuelve el dato de la cima sin eliminarlo
     * Lanza una excepción si la pila está vacía
     */
    @Override
    public T consultar() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía.");
        }

        return cima.getDato();
    }

    /*
     * Verifica si la pila está vacía
     * Retorna true si no hay ningún nodo en la cima
     */
    @Override
    public boolean estaVacia() {
        return cima == null;
    }

    // ======================
    // MÉTODOS ADICIONALES
    // ======================

    /*
     * Muestra todos los elementos de la pila desde la cima hacia abajo
     */
    public void mostrar() {
        Nodo<T> actual = cima;

        while (actual != null) {
            System.out.println(actual.getDato());
            System.out.println("----------------------");
            actual = actual.getSiguiente();
        }
    }

    /*
     * Retorna la cantidad de elementos en la pila
     */
    public int tamaño() {
        int contador = 0;
        Nodo<T> actual = cima;

        while (actual != null) {
            contador++;
            actual = actual.getSiguiente();
        }

        return contador;
    }
}