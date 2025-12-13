/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trab.pratico1212;

/**
 *
 * @author aurel
 */
public class SistemaVendas{
    public static void main(String[] args) {
        Onibus onibus = new Onibus(); //máx. 3 conexões simultêneas

        System.out.println("Sistema Iniciado"); 

        for (int i = 1; i <= 7; i++) {
            new Thread(new Agente(onibus, "Agente " + i)).start();
        }
    }
}