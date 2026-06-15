package Ejercicio4;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main (String[] args)
    {

        Scanner scan = new Scanner(System.in);
        int num1;
        int num2;
        try{
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");

            System.out.println("Seleccione una opcion");
            int opcion = scan.nextInt();

            System.out.println("Ingrese el primer numero: ");
            num1 = scan.nextInt();

            System.out.println("Ingrese el segundo numero: ");
            num2 = scan.nextInt();

            switch(opcion){
            case 1:
                System.out.println("Resultado de suma: " + (num1 + num2));
                break;
            case 2:
                System.out.println("Resultado resta: " + (num1 - num2));
                break;
            case 3:
                System.out.println("Resultado multiplicacion: " + (num1 * num2));
                break;
            case 4:
                System.out.println("Resultado division: " + (num1/num2));
                break;
            default:
                System.out.println("Opcion invalida");
        }
        }catch(InputMismatchException e){
            System.out.println("Error, debe ingresar un numero");

        }catch(ArithmeticException e){
            System.out.println("Error, no se puede dividir entre cero");

        }finally{
            System.out.println("Proceso finalizado");
            scan.close();
        }

        
    }
    
}
