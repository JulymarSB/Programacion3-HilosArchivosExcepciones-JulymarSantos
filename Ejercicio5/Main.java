package Ejercicio5;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args){

        
        int opcion;

        do{
        mostrarMenu();
        opcion = scan.nextInt();
        scan.nextLine();

        switch(opcion){
            case 1:
                agregarActividad();
                break;
            case 2:
                mostrarActividades();;
                break;
            case 3:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opcion invalida");
                break;
        }

        }while(opcion != 3);
    }

    public static void mostrarMenu(){
        System.out.println("=== Registro de actividades ===");
        System.out.println("1. Agregar Actividades");
        System.out.println("2. Mostrar Actividades");
        System.out.println("3. Salir");
    }

    public static void agregarActividad(){
        System.out.println("Escribe la actividad: ");
        String actividad = scan.nextLine();
        try{
            FileWriter escritor = new FileWriter("actividades.txt", true);
            escritor.write(actividad + "\n");
            escritor.close();
            System.out.println("Guardado");
        }catch(IOException e){
            System.out.println ("Error al guardar");
        }
    }

    public static void mostrarActividades(){
        try{
            BufferedReader lector = new BufferedReader(new FileReader("actividades.txt"));
            String linea;

            while((linea = lector.readLine()) != null){
                System.out.println("-" + linea);

            }
            lector.close();
        }catch(FileNotFoundException e){
            System.out.println("No hay actividades aun.");
        }catch(IOException e){
            System.out.println("Error al leer el archivo");
        }
    }
    
}
