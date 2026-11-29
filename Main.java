/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.listas;
/**
 *
 * @author Humberto
 */
public class Main {
    public static void main(String[] args){

        ListaDoble lista = new ListaDoble();

        // PRUEBA 1: Insertar ordenado
        System.out.println("=== INSERTAR ORDENADO ===");

        int[] datos = {25, 5, 40, 10, 30, 20, 15};

        for(int dato : datos)
        {
            lista.insertarOrdenado(dato);
            System.out.println("Insertando: " + dato);
            System.out.println(lista);
        }

        // PRUEBA 2: Insertar en posicion
        System.out.println("\n=== INSERTAR EN POSICION ===");

        lista.insertarEnPosicion(0, 1);
        System.out.println("Insertar al inicio:");
        System.out.println(lista);

        lista.insertarEnPosicion(3, 12);
        System.out.println("Insertar en medio:");
        System.out.println(lista);

        lista.insertarEnPosicion(lista.getTamanio(), 50);
        System.out.println("Insertar al final:");
        System.out.println(lista);

        // PRUEBA 3: Eliminar por valor
        System.out.println("\n=== ELIMINAR POR VALOR ===");

        System.out.println("Eliminar 20: " + lista.eliminarPorValor(20));
        System.out.println(lista);

        System.out.println("Eliminar 100: " + lista.eliminarPorValor(100));

        // PRUEBA 4: Eliminar en posicion
        System.out.println("\n=== ELIMINAR EN POSICION ===");

        System.out.println("Dato eliminado: " + lista.EliminarEnPosicion(3));
        System.out.println(lista);

        // PRUEBA 5: Eliminar ultimo
        System.out.println("\n=== ELIMINAR ULTIMO ===");

        System.out.println("Eliminado: " + lista.eliminarUltimo());
        System.out.println(lista);

        // PRUEBA 6: Imprimir en ambos sentidos
        System.out.println("\n=== IMPRESION EN AMBOS SENTIDOS ===");

        System.out.println("De cabeza a cola:");
        System.out.println(lista);

        System.out.println("De cola a cabeza:");
        System.out.println(lista.imprimirInverso());

        System.out.println("Tamanio: " + lista.getTamanio());

        // PRUEBA 7: Casos especiales
        System.out.println("\n=== CASOS ESPECIALES ===");

        ListaDoble lista2 = new ListaDoble();

        System.out.println("Eliminar en lista vacia: " + lista2.eliminarUltimo());

        lista2.insertarOrdenado(10);

        System.out.println("Lista con un nodo:");
        System.out.println(lista2);

        lista2.eliminarUltimo();

        System.out.println("Lista vacia: " + lista2.EstaVacio());
        System.out.println("Tamanio: " + lista2.getTamanio());

        lista2.insertarAlFinal(15);
        lista2.eliminarPorValor(15);

        System.out.println("Lista vacia: " + lista2.EstaVacio());

        // PRUEBA 8: Posicion invalida
        System.out.println("\n=== VALIDAR POSICIONES ===");

        try
        {
            lista.EliminarEnPosicion(-1);
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            lista.insertarEnPosicion(100, 80);
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
