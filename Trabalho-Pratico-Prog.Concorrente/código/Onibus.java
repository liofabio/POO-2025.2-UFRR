/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trab.pratico1212;

/**
 *
 * @author aurel
 */
import java.util.concurrent.Semaphore;

class Onibus {
    private int assentosDisponiveis = 5;
    
    private Semaphore controleAcesso = new Semaphore(3); //define o máximo que podem entrar por vez

    public void reservarAssento(String agente) {
        try {
            System.out.println(agente + " chegou na fila do sistema.");
            
            controleAcesso.acquire(); //a thread trava, se o número definido no Semaphore for atingido
            
            System.out.println("" + agente + " entrou no servidor.");

            synchronized (this) {
                Thread.sleep(1000); 
                
                if (assentosDisponiveis > 0) {
                    assentosDisponiveis--;
                    System.out.println(agente + " comprou. Assentos disponíveis: " + assentosDisponiveis + "");
                } else {
                    System.out.println(agente + " não conseguiu (Sem assentos).");
                }
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("" + agente + " desconectou.");
            controleAcesso.release(); 
        }  
    }
        public synchronized void cancelarPassagem() {
        assentosDisponiveis++;
        System.out.println("\nAlguém desistiu! Uma vaga foi liberada. Notificando lista de espera...\n");
        
        notifyAll(); 
    }
}    
