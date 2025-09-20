/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_24;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_24 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
         int califi;
         System.out.println("captura de calificacion:");
         califi = captu.nextInt();
         
        if((califi >= 90)&&(califi <= 100))
            System.out.println("CALIFICACION A");
        else if((califi >= 80)&&(califi <= 89))
            System.out.println("CALIFICACION B");
        else if((califi >= 70)&&(califi <= 79))
            System.out.println("CALIFICACION C");
        else if((califi >= 60)&&(califi <= 69))
            System.out.println("CALIFICACION D");
        else if((califi >= 0)&&(califi <= 59))
            System.out.println("CALIFICACION F");
        else{
            System.out.println("CALIFICACION NO VALIDA");
        }
        
         
    }
}
