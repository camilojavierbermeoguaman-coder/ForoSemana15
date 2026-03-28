/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package forosemana15;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ForoSemana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Map<String, String> agenda = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Bienvenido al gestor de contactos ---");
        agenda.put("Layla", "0985645321");
        agenda.put("Carlos", "0951672465");
        agenda.put("Camilo", "0996568497");
        agenda.put("Mathias", "0976456384");
        
        System.out.println("\n Contactos iniciales agregados con exito.");
        
        System.out.println("\n--- Lista de contactos registrados ---");
        for (Map.Entry<String, String> contacto : agenda.entrySet()) {
            System.out.println(" Nombre: " + contacto.getKey() +" Telefono: " + contacto.getValue());
        }
        
        System.out.print("\n Ingresar el nombre del contacto que desea buscar: ");
        String nombreEliminar = scanner.nextLine();
        
        if (agenda.containsKey(nombreEliminar)){
            agenda.remove(nombreEliminar);
            System.out.println(" El contacto ´" + nombreEliminar + "´ ha sido eliminado.");
        } else{
            System.out.println(" No se pudo eliminar. El contacto no existe.");
        }
        
        System.out.println("\n--- Lista de contactos actualizada ---");
        if (agenda.isEmpty()) {
            System.out.println("La agenda esta vacia.");
        } else {
            for (Map.Entry<String, String> contacto : agenda.entrySet()) {
                System.out.println(" Nombre: " + contacto.getKey() + " Telefono: " + contacto.getValue());
            }
        }
        
        scanner.close();
    }
    
}
