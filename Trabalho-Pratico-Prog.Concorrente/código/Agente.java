/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trab.pratico1212;

/**
 *
 * @author aurel
 */
class Agente implements Runnable {
    private Onibus onibus;
    private String nome;

    public Agente(Onibus onibus, String nome) {
        this.onibus = onibus;
        this.nome = nome;
    }

    @Override
    public void run() {
        onibus.reservarAssento(this.nome);
    }
}
