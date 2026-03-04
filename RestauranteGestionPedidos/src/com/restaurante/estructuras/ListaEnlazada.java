package com.restaurante.estructuras;

import com.restaurante.modelo.Pedido;

public class ListaEnlazada<T> {

    private Nodo<T> cabeza;

    public ListaEnlazada() {
        cabeza = null;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void mostrar() {
        Nodo<T> actual = cabeza;

        while (actual != null) {
            System.out.println(actual.getDato());
            System.out.println("-------------------------");
            actual = actual.getSiguiente();
        }
    }

    public int tamaño() {
        int contador = 0;
        Nodo<T> actual = cabeza;

        while (actual != null) {
            contador++;
            actual = actual.getSiguiente();
        }

        return contador;
    }

    public Pedido buscarPorNumero(int numero) {
        Nodo<T> actual = cabeza;

        while (actual != null) {
            Pedido p = (Pedido) actual.getDato();

            if (p.getNumeroPedido() == numero) {
                return p;
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public Nodo<T> getCabeza() {
        return cabeza;
    }
}