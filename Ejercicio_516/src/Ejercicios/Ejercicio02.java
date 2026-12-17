/*
 * Objetivo: lanzando los dados.
 * Autor: Noemi
 * Fecha: 11/12/2026
 */
package Ejercicios;

import libtarea3.Dado;

public class Ejercicio02 {

    public static void main(String[] args) {

        // 1. CONSULTA INICIAL DE VALORES GLOBALES

        // 1.1 NUMERO TOTAL DE DADOS CREADOS

        System.out.printf("Hasta ahora se han creado %d dados%n",
                Dado.getNumeroDadosCreados());

        // 1.2 NUMERO TOTAL DE LANZAMIENTOS

        System.out.printf("El número total de lanzamientos es %d llevados a cabo hasta el momento%n",
                Dado.getNumeroLanzamientosGlobal());

        // 1.3 CANTIDAD DE VECES QUE HAN SALIDO LAS CARAS 1, 2, 3 Y 4

        System.out.printf("La cantidad de veces que han salido los valores 1, 2, 3 y 4 hacen un total de %d veces%n",
                Dado.getNumeroVecesCaraGlobal(1)
                + Dado.getNumeroVecesCaraGlobal(2)
                + Dado.getNumeroVecesCaraGlobal(3)
                + Dado.getNumeroVecesCaraGlobal(4));

        // 2. INTENTAR CREAR Y LANZAMIENTO DE DADOS

        int errores = 0;

        for (int i = 1; i <= 10; i++) {

            try {

                // 2.1 CREAR DADO ALEATORIO ENTRE 0 Y 8 CARAS

                Dado dado = new Dado((int) (Math.random() * 9));

                // 2.2 LANZAR TANTAS VECES COMO CARAS TENGA

                for (int j = 0; j < dado.getNumeroCaras(); j++) {
                    dado.lanzar();
                }

                // 2.3 MOSTRAR RESULTADOS

                // 2.3.1 SERIE HISTORICA

                System.out.printf("%s%n",
                        dado.getSerieHistoricaLanzamientos());

                // 2.3.2 SUMA TOTAL
                // método que devuelve la suma.
                System.out.printf("%d%n",dado.getSumaPuntuacionHistorica());

            } catch (IllegalArgumentException ex1) {

                errores++;

                System.out.printf("Error al crear el dado: %s%n",
                        ex1.getMessage());
            }
        }

        System.out.printf("Número de errores: %d%n", errores);
        
        
        // 3. CONSULTA FINAL DE VALORES GLOBALES DE LA CLASE dado.
        
        //3.1 NUMERO TOTAL DE DADOS CREADOS
        
        System.out.printf("El número total de dados creados es: %d%n", Dado.getNumeroDadosCreados());
        
        // 3.2 NUMERO TOTAL DE LANZAMIENTOS
        
        System.out.printf("El número total de lanzamientos es: %d%n", Dado.getNumeroLanzamientosGlobal());

        // 3.3 CANTIDAD DE VECES QUE HAN SALIDO LAS CARAS CON VALORES 1, 2, 3 y 4
        
        System.out.printf("El número de veces que han salido las caras 1,2,3 y 4: %d%n", 
        		Dado.getNumeroVecesCaraGlobal(1)
                + Dado.getNumeroVecesCaraGlobal(2)
                + Dado.getNumeroVecesCaraGlobal(3)
                + Dado.getNumeroVecesCaraGlobal(4));
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
}
