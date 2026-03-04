/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uea_semana.pkg11_.matriz.pkg5x5;

import java.util.Scanner;

/**
 *
 * @author Angel
 */
public class UEA_SEMANA11_Matriz5x5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
        int [][] matriz = new int [5][5];
        
        for (int i = 0; i<5; i++){
            for (int j = 0; j<5; j++){
                
                System.out.print("Valor de Matriz ["+i+"]["+j+"]:");
                matriz [i][j] = sc.nextInt();
            }
        }
        
        System.out.println();
        
        System.out.println("MATRIZ INGRESADA");
        
        System.out.println();
        
        for (int i = 0; i<5; i++){
            for (int j = 0; j<5; j++){
                
                System.out.print(matriz [i][j] + "\t");
            }
            
            System.out.println();
        }
        
        System.out.println();
    }
    
}
