/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uao.ejercicio1;

/**
 *
 * @author USER
 */
public class Numero {
    int valor;

    public Numero(int valor) {
        this.valor = valor;
    }

    public int contarValor(){
        String valorString = String.valueOf(Math.abs(valor));
        return valorString.length();
    }
}
