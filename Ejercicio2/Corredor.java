package Ejercicio2;

public class Corredor extends Thread{

    private String nombre;
    private int metro;
    private static boolean hayGanador = false;

    public Corredor(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void run(){
        System.out.println(nombre + " inicio la carrera");
        
        for(metro = 1; metro <=10; metro++){
            System.out.println(nombre + " avanzo al metro " + metro);
             try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println("Interrumpido");
            }

        }
        if(!hayGanador){
            hayGanador = true;
            System.out.println(nombre + " llego primero a la meta ");
           
        }else{
            System.out.println(nombre + " llego a la meta");
        }
            
    }
}