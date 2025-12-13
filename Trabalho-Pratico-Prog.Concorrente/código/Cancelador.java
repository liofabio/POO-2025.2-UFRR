/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trab.pratico1212;

/**
 *
 * @author aurel
 */
class Cancelador implements Runnable {
    private Onibus onibus;

    public Cancelador(Onibus onibus) {
        this.onibus = onibus;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(2000); //teste 1
            onibus.cancelarPassagem();
            
            Thread.sleep(1000); //teste 2
            onibus.cancelarPassagem();
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
