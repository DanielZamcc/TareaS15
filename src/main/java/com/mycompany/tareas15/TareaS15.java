/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareas15;

import java.util.HashMap;
import java.util.Map;

public class TareaS15 {
    public static void main(String[] args) {
        Map<String, String> contactos = new HashMap<>();
        System.out.println(" Sistema de Gestion de Contactos Iniciado ");

        contactos.put("Andrea Gomez", "0994234567");
        contactos.put("Daniel Ruiz", "0987456321");
        contactos.put("Maria Silva", "0971122334");
        System.out.println(" Se han agregado 3 contactos iniciales con exito.");

        System.out.println("\n Lista de Contactos Actual:");
        for (Map.Entry<String, String> entrada : contactos.entrySet()) {
            System.out.println(" - " + entrada.getKey() + ": " + entrada.getValue());
        }

        String contactoABuscar = "Daniel Ruiz";
        System.out.println("\n🔍 Buscando a '" + contactoABuscar + "' en la agenda...");
        if (contactos.containsKey(contactoABuscar)) {
            System.out.println("  -> Encontrado: El numero de " + contactoABuscar + " es " + contactos.get(contactoABuscar));
        } else {
            System.out.println("  -> Contacto no encontrado.");
        }

        String contactoAEliminar = "Andrea Gomez";
        System.out.println("\n🗑️ Eliminando a '" + contactoAEliminar + "' de la agenda...");
        if (contactos.containsKey(contactoAEliminar)) {
            contactos.remove(contactoAEliminar);
            System.out.println("  -> '" + contactoAEliminar + "' ha sido eliminado correctamente.");
        }

        System.out.println("\n Lista de Contactos Final:");
        for (Map.Entry<String, String> entrada : contactos.entrySet()) {
            System.out.println(" - " + entrada.getKey() + ": " + entrada.getValue());
        }
    }
}


   
