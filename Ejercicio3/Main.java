package Ejercicio3;

import java.util.Scanner;

public class Main {

    public static void validarEdad(int edad) throws EdadInvalidaExcepcion{
        if(edad < 18){
            throw new EdadInvalidaExcepcion("Debe ser mayor de edad.");
        }
    }
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        int edad;
        System.out.println("Ingrese su edad");
        edad = scan.nextInt();

        try{
            validarEdad(edad);
            System.out.println("Edad valida");
        }catch(EdadInvalidaExcepcion e){
                System.out.println(e.getMessage());
        }
    }
}
