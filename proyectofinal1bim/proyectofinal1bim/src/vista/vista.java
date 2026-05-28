/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista;

import controlador.AlbumControlador;
import java.util.List;
import java.util.Scanner;
import modelo.Cromo;
public class vista {
    public static void main(String[] args) {
        AlbumControlador controlador = new AlbumControlador();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        System.out.println("=== SISTEMA DE ÁLBUM PANINI ===");
        
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Mostrar mercado de jugadores (Base .dat)");
            System.out.println("2. Comprar y abrir un Sobre (5 cromos al azar)");
            System.out.println("3. Ver Progreso del Álbum y Faltantes");
            System.out.println("4. Listar Cromos Repetidos");
            System.out.println("5. Intercambiar un cromo");
            System.out.println("6. Salir");
            System.out.print("Selección: ");
            
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- JUGADORES REGISTRADOS EN SISTEMA ---");
                    for (Cromo c : controlador.getBaseCromosDisponibles()) {
                        System.out.println(c);
                    }
                    break;
                case 2:
                    System.out.println("\nAbriendo sobre...");
                    List<Cromo> sobre = controlador.simularSobre(5);
                    for (Cromo c : sobre) {
                        System.out.println(" > " + c);
                    }
                    break;
                case 3:
                    System.out.println("\n--- ESTADO DEL ÁLBUM ---");
                    System.out.printf("Porcentaje completado: %.2f%%\n", controlador.obtenerPorcentajeLlenado());
                    System.out.println("Faltan por pegar: " + controlador.obtenerCantidadFaltantes());
                    System.out.println("Total pegados: " + controlador.obtenerPegados().size());
                    break;
                case 4:
                    System.out.println("\n--- REPETIDOS DISPONIBLES ---");
                    List<Cromo> reps = controlador.obtenerRepetidos();
                    if (reps.isEmpty()) {
                        System.out.println("No tienes repetidos.");
                    } else {
                        for (Cromo c : reps) System.out.println(" [R] " + c);
                    }
                    break;
                case 5:
                    System.out.print("Código del repetido que darás (Ej: ARG-01): ");
                    String propio = sc.nextLine();
                    System.out.print("Código del cromo que recibirás (Ej: BRA-02): ");
                    String deseado = sc.nextLine();
                    if (controlador.intercambiarCromo(propio, deseado)) {
                        System.out.println("¡Cambio exitoso!");
                    } else {
                        System.out.println("No se pudo realizar el intercambio.");
                    }
                    break;
                case 6:
                    System.out.println("Datos guardados. ¡Adiós!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 6);
        sc.close();
    }
}


    

