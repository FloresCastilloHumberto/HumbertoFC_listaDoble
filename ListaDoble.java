/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.listas;

/**
 *
 * @author Humerto
 */
public class ListaDoble {
    private int tamanio;
    private nodoDoble cabeza;
    private nodoDoble cola; 
    
    public ListaDoble(){
        tamanio = 0;
        cabeza=null;
        cola=null;
    }
    
    public boolean EstaVacio(){
        return cabeza == null;
    }

    /**
     * @return the tamanio
     */
    public int getTamanio() {
        return tamanio;
    }
    
     public boolean buscar (int dato){
        nodoDoble aux = cabeza; 
        while(aux!=null)
        {
            if(aux.getDato()==dato)
            {
                return true; 
            }
            aux = aux.getSiguiente();
        }
        return false; 
    }
    
          
    @Override  
    public String toString(){
    String res = "";
    nodoDoble aux = cabeza;
    while (aux != null) // recorre hasta el ultimo nodo (y no truena si la lista esta vacia)
    {
        res = res + "<-- [" + aux.getDato() + "] -> ";
        aux = aux.getSiguiente();
    }
    res = res + "NULL";
    return res;
   }
    
    public nodoDoble obtenerNodo(int pos){
        //Validamos el rango de valores que nos pueden solicitar
        if(pos <= 0 || pos > tamanio){
            throw new IllegalStateException("Posicion no valida : " + pos + "Rango valido del 1 al " + tamanio);
        }
        
        nodoDoble aux = cabeza;
        for(int i=1; i<pos; i++){
            aux = aux.getSiguiente();
        }
        return aux;
    }
    
    public void actualizar(int pos, int dato){
        nodoDoble referencia = obtenerNodo(pos);
        referencia.setDato(dato);
    }
    
    public void insertarAlinicio(int dato){
        nodoDoble nuevo = new nodoDoble(dato);
        //caso uno en casso de que la lista este vacia
        if(EstaVacio())
        {
            cola = nuevo; 
        }
        else{
            //caso 2 la lista no esta vacia
             nuevo.setSiguiente(cabeza);
             cabeza.setAnterior(nuevo);
        }
        tamanio++;
        cabeza = nuevo; 
    }
    
    public boolean eliminarUltimo(){
        // Caso 1: La lista esta vacia
        if(EstaVacio())
        {
            return false;
        }

        // Caso 2: La lista tiene un solo nodo
        if(cabeza == cola)
        {
            cabeza = null;
            cola = null;
        }
        else
        {
            // Caso 3: La lista tiene varios nodos
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }

        tamanio--;

        return true;
    }
    
    public void insertarAlFinal(int dato){
    // Creamos nuestro nodo
    nodoDoble nuevo = new nodoDoble(dato);
    // Caso 1: La lista está vacía
    if(EstaVacio())
    {
        cabeza = nuevo;
    }
    // Caso 2: La lista tiene elementos
    else
    {
        nuevo.setAnterior(cola);
        cola.setSiguiente(nuevo);  
    }
    tamanio++;
    cola = nuevo;
    }
    
    public int EliminarAlInicio(){
        if(EstaVacio()){
            throw new IllegalStateException("Lista vacia");
        }

        int dato = cabeza.getDato();

        // Caso 1: La lista tiene un solo nodo
        if(cabeza == cola){
            eliminarUltimo();
            return dato;
        }

        // Caso 2: La lista tiene varios nodos
        cabeza = cabeza.getSiguiente();
        cabeza.setAnterior(null);

        tamanio--;
        return dato;
    }
    
    
    public int EliminarEnPosicion(int pos){
        // Validar la posicion
        if(pos < 0 || pos >= tamanio)
        {
            throw new IndexOutOfBoundsException("Posicion invalida");
        }

        // Caso 1: Eliminar el primer nodo
        if(pos == 0)
        {
            return EliminarAlInicio();
        }

        // Caso 2: Eliminar el ultimo nodo
        if(pos == tamanio - 1)
        {
            int dato = cola.getDato();
            eliminarUltimo();
            return dato;
        }

        // Caso 3: Eliminar un nodo intermedio
        nodoDoble aux = obtenerNodo(pos + 1);

        int dato = aux.getDato();

        aux.getAnterior().setSiguiente(aux.getSiguiente());
        aux.getSiguiente().setAnterior(aux.getAnterior());

        tamanio--;

        return dato;
    }
    
     
    public void insertarEnPosicion(int pos, int dato){
        // Validar la posicion
        if(pos < 0 || pos > tamanio)
        {
            throw new IndexOutOfBoundsException("Posicion invalida");
        }
        // Caso 1: Insertar al inicio
        if(pos == 0)
        {
            insertarAlinicio(dato);
            return;
        }
        // Caso 2: Insertar al final
        if(pos == tamanio)
        {
            insertarAlFinal(dato);
            return;
        }
        // Caso 3: Insertar en medio
        nodoDoble nuevo = new nodoDoble(dato);
        nodoDoble aux = obtenerNodo(pos + 1);

        nuevo.setAnterior(aux.getAnterior());
        nuevo.setSiguiente(aux);

        aux.getAnterior().setSiguiente(nuevo);
        aux.setAnterior(nuevo);

        tamanio++;
    }
    
    public boolean eliminarPorValor(int valor){
        nodoDoble aux = cabeza;

        while(aux != null)
        {
            if(aux.getDato() == valor )
            {
                // Caso 1: El nodo es la cabeza
                if(aux == cabeza)
                {
                    EliminarAlInicio();
                    return true;
                }

                // Caso 2: El nodo es la cola
                if(aux == cola)
                {
                    return eliminarUltimo();
                }

                // Caso 3: El nodo esta en medio
                aux.getAnterior().setSiguiente(aux.getSiguiente());
                aux.getSiguiente().setAnterior(aux.getAnterior());

                tamanio--;
                return true;
            }
            aux = aux.getSiguiente();
        }

        // No se encontro el dato
        return false;
    }
    
    /**
    * Inserta un nodo manteniendo el orden ascendente.
    * Precondicion: La lista debe estar ordenada.
    * Complejidad: O(n).
    * @param dato Valor que se desea insertar.
    */
   public void insertarOrdenado(int dato){

       // Caso A: La lista esta vacia
       if(EstaVacio())
       {
           insertarAlinicio(dato);
           return;
       }

       // Caso B: Insertar al inicio
       if(dato <= cabeza.getDato())
       {
           insertarAlinicio(dato);
           return;
       }

       // Caso C: Insertar al final
       if(dato >= cola.getDato())
       {
           insertarAlFinal(dato);
           return;
       }

       // Caso D: Insertar en medio
       nodoDoble aux = cabeza;

       // Revisamos el siguiente para encontrar el nodo
       // anterior a la posicion donde vamos a insertar.
       while(aux.getSiguiente() != null &&
             aux.getSiguiente().getDato() < dato)
       {
           aux = aux.getSiguiente();
       }

       nodoDoble nuevo = new nodoDoble(dato);

       nuevo.setSiguiente(aux.getSiguiente());
       nuevo.setAnterior(aux);

       aux.getSiguiente().setAnterior(nuevo);
       aux.setSiguiente(nuevo);

       tamanio++;
   }
   
   // Recorre la lista desde la cola hasta la cabeza
    public String imprimirInverso(){
        String res = "";
        nodoDoble aux = cola;

        while(aux != null){
            res = res + "<-- [" + aux.getDato() + "] -> ";
            aux = aux.getAnterior();
        }

        res = res + "NULL";
        return res;
    }
}
