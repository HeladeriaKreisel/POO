/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject6;

import java.util.ArrayList;

/**
 * Clase principal: Debe tener el mismo nombre que el archivo.
 */
public class Mavenproject6 {

    public static void main(String[] args) {
        // 1. Creamos la instancia de la Cesta
        Cesta miCesta = new Cesta();

        // 2. Agregamos objetos de la clase Producto al ArrayList (Vector)
        miCesta.agregar(new Producto("Manzana"));
        miCesta.agregar(new Producto("Pan"));
        miCesta.agregar(new Producto("Leche"));

        // 3. Mostramos el contenido
        System.out.println("--- Contenido de la Cesta ---");
        miCesta.mostrarCesta();
    }
}

/**
 * Clase Producto: Representa los elementos que irán dentro del vector.
 */
class Producto {
    String nombre;

    Producto(String nombre) {
        this.nombre = nombre;
    }
}

/**
 * Clase Cesta: Contiene el ArrayList (Vector) y los métodos para manipularlo.
 */
class Cesta {
    // Definición del vector (ArrayList) como atributo
    private ArrayList<Producto> lista = new ArrayList<>();

    // Método para insertar elementos al vector
    public void agregar(Producto p) {
        lista.add(p);
    }

    // Método para recorrer y mostrar el vector
    public void mostrarCesta() {
        if (lista.isEmpty()) {
            System.out.println("La cesta está vacía.");
        } else {
            for (Producto p : lista) {
                System.out.println("Producto en cesta: " + p.nombre);
            }
        }
    }
}