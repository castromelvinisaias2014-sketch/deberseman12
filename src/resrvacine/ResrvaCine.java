/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package resrvacine;
import static java.lang.System.out;
import java.util.Scanner;

/**
 *
 * @author Melvin
 */
public class ResrvaCine {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear matriz de 3 filas y 4 columnas
        try ( 
                Scanner teclado = new Scanner (System.in)) {
            // Crear matriz de 3 filas y 4 columnas
            int[][] asientos = new int[3][4];
     
            System.out.print("Ingrese fila (0 a 2): ");
            int f = teclado.nextInt ();
            System.out.println("Ingrese columna (0 a 3): ");
            int c = teclado.nextInt();
          
            asientos[f][c] = 1;
            
            // Mostrar estado de la sala
            System.out.println("\nEstado de la sala:");

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        }
      
 
    }
}
    
    

