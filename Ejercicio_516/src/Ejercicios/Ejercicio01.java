/*
 * Objetivo: uso de cuentas bancarias.
 * Autor: Noemi
 * Fecha: 11/12/2026
 */
package Ejercicios;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import libtarea3.CuentaBancaria;

public class Ejercicio01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);


        // 1. DECLARAR LAS VARIABLES DE REFERENCIA


        CuentaBancaria cuentaPrivada;
        CuentaBancaria cuentaConjunta;
        CuentaBancaria cuentaFamiliar;

        //__________________________________________________________________________________________________________________________


        // 2. CREAR LAS TRES CUENTAS BANCARIAS



        
        // _____________________________________________
        // PRIMERO VAMOS A CREAR EXCEPCIONES PARA RESOLVERLAS:
        // ________________________________________________

      
 
        // 2.1. COMPROBAR EXCEPCIÓN: FECHA NO VÁLIDA

        try {
            cuentaPrivada = new CuentaBancaria(200.00, LocalDate.of(2027, 9, 1));

        } catch (IllegalArgumentException ex) {
            System.out.printf("2.1- %s" ,ex.getMessage());

        }

        System.out.printf("\n________________________________________________________");


        
        
        
     // 2.2 COMPROBAR EXCEPCIÓN: SALDO NEGATIVO


        try {

            cuentaPrivada = new CuentaBancaria(-200);

        } catch (IllegalArgumentException ex) {

            System.out.printf("\n2.2- %s", ex.getMessage());
             

        } 
        
        System.out.printf("\n________________________________________________________");

        
        // 2.3. CUENTA VÁLIDA Y LÍMITE DE -200 000 AL DESCUBIERTO, CONSTRUCTOR DE TRES PARÁMETROS.
        
   
    	try {
    		
            cuentaPrivada = new CuentaBancaria(1000.00, LocalDate.of(2021, 07, 01) , -200.00);

    	} catch (IllegalArgumentException ex1) {
    		System.out.printf(ex1.getMessage());
            cuentaPrivada = new CuentaBancaria(); // crea e inicializa la cuenta

    	}



        

        // 2.4 CUENTA VÁLIDA CON SALDO INICIAL Y FECHA DE CREACION, CONSTRUCTOR DE DOS PARÁMETROS.
        
    	
    	try {
        cuentaConjunta = new CuentaBancaria(200, LocalDate.of(2021, 07, 01));
    	
    	} catch (IllegalArgumentException ex1) {
    		System.out.printf(ex1.getMessage());
    		
    		cuentaConjunta = new CuentaBancaria();
    		
    	}
        
        System.out.printf("\n________________________________________________________");

        // 2.5 CUENTA VÁLIDA CON VALORES POR OMISIÓN, CONSTRUCTOR SIN PARÁMETROS
        
    	try {
        cuentaFamiliar = new CuentaBancaria();
    	
    	} catch (IllegalArgumentException ex1) {
    		System.out.printf(ex1.getMessage());
    		
    		cuentaFamiliar = new CuentaBancaria();
    	}
    	
        System.out.printf("\n________________________________________________________");

    	
    	
    	
        //__________________________________________________________________________________________________________________________

        
        // 3. OBTENER INFORMACIÓN DE LA cuentaPrivada y mostrarla por pantalla
        
        // 1. IDENTIFICADOR
        
        System.out.printf("\nIdentificador: %s" , cuentaPrivada.getId());
        System.out.println("\n________________________________________________________");

        
        // 2. FECHA DE CREACION 
        
        System.out.printf("\nFecha de creación de la cuenta: %s" ,cuentaPrivada.getFechaCreacion());
        System.out.printf("\n________________________________________________________");

        
        // 3. LÍMITE DE DESCUBIERTO
        
        System.out.printf("\nLímite de descubierto de la cuenta: %.2f €%n",cuentaPrivada.getLimiteDescubierto());
        System.out.printf("\n________________________________________________________");

        // 4. SI LA CUENTA ESTÁ EMBARGADA O NO
        
        System.out.printf("\nLa cuenta está embargada %s",cuentaPrivada.isEmbargada());
        System.out.printf("\n________________________________________________________");

        // 5. SI LA CUENTA ESTÁ DESCUBIERTA O NO
        
        System.out.printf("\nLa cuenta está descubierta: %s",cuentaPrivada.isDescubierta());
        System.out.println("\n________________________________________________________");

        
        // 6. EL NÚMERO DE DÍAS QUE LLEVA LA CUENTA ABIERTA
        
        System.out.printf("\nTiempo que lleva abierta la cuenta: %s %s",cuentaPrivada.getDiasCuenta() , "días.");
        System.out.printf("\n________________________________________________________\n");

        
        
        
        //__________________________________________________________________________________________________________________________
        
        // 4. OPERACIONES SOBRE LAS CUENTAS
        
        // 4.1 INGRESAR 100 EUROS EN LA CUENTA FAMILIAR
        
        try {
        	
        	cuentaFamiliar.ingresar(100);

            System.out.printf("Ingresamos %.2f euros en la cuenta familiar...\n", 100.0);


            
        } catch (IllegalArgumentException ex) {
            System.out.printf(ex.getMessage());
        	
        }
        
        // 4.2 EXTRAER 100 EUROS DE LA CUENTA CONJUNTA
        
        try {
            cuentaConjunta.extraer(100);

            System.out.printf("Extraemos %.2f euros de la cuenta conjunta...\n", 100.0);
 


        } catch (IllegalArgumentException ex) {
            System.out.printf("%s", ex.getMessage());
        }
        
        // 4.3 TRANSFERIR 1100 EUROS DE LA CUENTA PRIVADA A LA FAMILIAR
        
        try {
            cuentaPrivada.transferir(1100, cuentaFamiliar);

            System.out.printf("Transferimos %.2f euros de la cuenta privada a la familiar...\n", 1100.0);

        } catch (IllegalArgumentException ex) {
            System.out.printf("%s", ex.getMessage());

        } catch (IllegalStateException ex2) {
            System.out.printf("%s", ex2.getMessage());
        }
        
        //__________________________________________________________________________________________________________________________
        
        

        // 5. MOSTRAR INFORMACION SOBRE EL ESTADO FINAL DE CADA UNA DE LAS CUENTAS
        
        // 5.1 ESTADO FINAL DE LA CUENTA PRIVADA
        System.out.printf("\n******************************************************\n");
        System.out.printf("\nESTADO DE LA CUENTA PRIVADA: %s",cuentaPrivada.toString());
        
        // 5.2 ESTADO FINAL DE LA CUENTA CONJUNTA
        System.out.printf("\n******************************************************\n");

        System.out.printf("\nESTADO DE LA CUENTA CONJUNTA: %s",cuentaConjunta.toString());
        
        // 5.3 ESTADO FINAL DE LA CUENTA FAMILIAR
        System.out.printf("\n******************************************************\n");

        System.out.printf("\nESTADO DE LA CUENTA FAMILIAR: %s",cuentaFamiliar.toString());
        
        
 
    }
    }

