/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class TareaSemana15 {

    public class AgendaContactos {

        // Diccionario: nombre -> telefono
        private static final HashMap<String, String> agenda = new HashMap<>();
        private static final Scanner sc = new Scanner(System.in);

        private static void menu() {
            System.out.println("\n=== AGENDA DE CONTACTOS ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Elige una opción (1-5): ");
        }

        private static void agregarContacto() {
            System.out.print("Nombre del contacto: ");
            String nombre = sc.nextLine().trim();

            System.out.print("Teléfono: ");
            String telefono = sc.nextLine().trim();

            if (agenda.containsKey(nombre)) {
                System.out.println("⚠️ Ya existe ese contacto. Se actualizará el número.");
            }
            agenda.put(nombre, telefono);
            System.out.println("✅ Contacto guardado.");
        }

        private static void mostrarContactos() {
            if (agenda.isEmpty()) {
                System.out.println("📭 No hay contactos guardados.");
                return;
            }

            System.out.println("\n--- Lista de contactos ---");
            // Recorrer elementos (operación básica)
            for (Map.Entry<String, String> entry : agenda.entrySet()) {
                System.out.println("- " + entry.getKey() + ": " + entry.getValue());
            }
        }

        private static void buscarContacto() {
            System.out.print("Nombre a buscar: ");
            String nombre = sc.nextLine().trim();

            if (agenda.containsKey(nombre)) {
                System.out.println("🔎 " + nombre + " -> " + agenda.get(nombre));
            } else {
                System.out.println("❌ Contacto no encontrado.");
            }
        }

        private static void eliminarContacto() {
            System.out.print("Nombre a eliminar: ");
            String nombre = sc.nextLine().trim();

            if (agenda.containsKey(nombre)) {
                agenda.remove(nombre); // Eliminar (operación básica)
                System.out.println("🗑️ Contacto eliminado.");
            } else {
                System.out.println("❌ No existe ese contacto.");
            }
        }

        public static void main(String[] args) {
            while (true) {
                menu();
                String opcion = sc.nextLine().trim();

                switch (opcion) {
                    case "1" ->
                        agregarContacto(); // Agregar datos
                    case "2" ->
                        mostrarContactos(); // Mostrar información almacenada
                    case "3" ->
                        buscarContacto(); // Buscar
                    case "4" ->
                        eliminarContacto(); // Eliminar
                    case "5" -> {
                        System.out.println("👋 ¡Programa finalizado!");
                        return;
                    }
                    default ->
                        System.out.println("⚠️ Opción inválida. Intenta de nuevo.");
                }
            }
        }
    }
}
