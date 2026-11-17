/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package introfunciones;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author oscar
 */
public class IntroFunciones {

    /**
     * Desarrollar un algoritmo que permita
     * encontrar 
     * 1. la longitud de una cadena,
     * 2. Transformar una cadena en mayusculas o minusculas
     * 3. Encontrar una cadena dentro de un texto
     * 
     * El ejercicio dura todo el tiempo que sea necesario!
     * 
     * Elementos de una Funcion
     * 1. Modificador de Acceso (Publico, Privado, Protegido)
     * 2. Tipo de Dato a Retornar 
     *      int -> Devuelve entero
     *      DOUBLE -> devuelve decimal
     *      String -> Devuelve Cadena
     *      Char -> Devuelve una sola caracter
     *      void -> No Retorna Absolutamente NADA!!!
     * 
     * 3. Nombre de la Funcion / Metodo
     * 4. Parametros de trabajo
     *      Puede ser mas de un parametro, separados por comas
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        Random rd = new Random();
        
        String texto = "john Doe";
        String frase = "CaSi miro";
        int longitud = 0;
        String transformacion = "de algo";
        String resultado = "";
        boolean estado = true;
        int seleccion=0;
        char opcion='1';
        
        do{
            System.out.println("Menu de Tratamientos");
            System.out.println("--------------------");
            System.out.println("1. Longitud de Cadena");
            System.out.println("2. Transformacion de Cadena");
            System.out.println("3. Cadena dentro de Cadena");
            System.out.println("4. Salida");
            System.out.print("Seleccion: ");
            seleccion = scan.nextInt();
            scan.nextLine(); //Limpieza de Buffer
            
            System.out.println("Escribe la frase a tratar: ");
            texto = scan.nextLine();
            
            switch (seleccion) {
                case 1:
                    //System.out.println("Has selecciona una opcion ");
                    
                    MensajeInicial();//Funcion #1
                    
                    MensajeTexto(texto,"Longitud de Cadena");//Funcion #2
                    
                    longitud = texto.length();
                    
                    System.out.printf("Longitud: %d",longitud);
                    System.out.println("");
                    break;
                 
                case 2:
                    //System.out.println("Has seleccionado una opcion");
                    MensajeInicial();
                    MensajeTexto(texto,"Transformacion de Cadena");//Funcion #2                   
                    
                    System.out.println("A.Mayusculas, B.Minusculas");
                    System.out.print("Opcion: ");
                    opcion = scan.next().charAt(0);
                    
                    transformacion = MensajeTransformado(opcion, frase);//Funcion #3
                    
                    System.out.printf("Resultado: %s\n",transformacion);
                break;
                
                case 3:
                    
                    MensajeInicial();
                    MensajeTexto(texto,"Cadena dentro de Cadena");//Funcion #2
                        
                    frase = texto.substring(1,5);
                    System.out.printf("Resultado: %s\n",frase);
                break;    
                
                case 4:
                    estado = false;
                    System.out.println("Muchas gracias, hasta luego!");
                default:
                    System.out.println("escogiste cualquier cosa, menos 1 - 4");
            }//Fin de Switch
            
        }while (estado);
        
        
    }//Fin de Main
    
    
    public static void MensajeInicial(){
            System.out.println("Has selecciona una opcion ");
            System.out.println("Entre las diferentes opciones");
            System.out.println("Escogiste una de ellas...que es \n");
        
    }//Fin de Mensaje Inicial
    
    public static void MensajeTexto(String algunTexto,String frase){
        System.out.println("--------------------------------");
        System.out.println("El texto que se necesita es:");
        System.out.printf("Texto: %s\n",algunTexto);
        System.out.println("--------------------------------\n");
        System.out.println("Tratamiento a Seguir");
        System.out.println(frase);
    }

    public static String MensajeTransformado(char letraSel, String lafrase){
        
        String textoConvertido ;
        if(letraSel=='A')
        {
            textoConvertido = lafrase.toUpperCase();
        }else{
            textoConvertido = lafrase.toLowerCase();
        }
        
        return textoConvertido;
    }
}//Fin de Class
