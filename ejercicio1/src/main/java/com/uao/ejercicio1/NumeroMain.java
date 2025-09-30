/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.ejercicio1;

/**
 *
 * @author USER
 */
public class NumeroMain {
    public static void main(String[] args){
        Numero numeroUno = new Numero(3456);
        System.out.printf("El numero %d tiene %d digitos.\n", numeroUno.valor, numeroUno.contarValor());

        Numero numeroDos = new Numero(-23);
        System.out.printf("El numero %d tiene %d digitos.\n", numeroDos.valor, numeroDos.contarValor());
    }
}

