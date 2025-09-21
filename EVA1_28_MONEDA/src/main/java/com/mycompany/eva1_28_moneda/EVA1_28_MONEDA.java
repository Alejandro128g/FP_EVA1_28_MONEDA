/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_28_moneda;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA1_28_MONEDA {

    public static void main(String[] args) {
        Scanner captu=new Scanner(System.in);
        int usuario;
        
        
        
        usuario=captu.nextInt();
        System.out.println(Math.random());
        
        
        
        if(usuario>=0.5){
            System.out.println("AGILA");   
       }else
         if(usuario>=5){
            System.out.println("CELLO"); 
         }
    }
}
