package Ejercicio2;

public class Main {
    public static void main (String[] args){

        Corredor corredor1 = new Corredor("Junior");
        Corredor corredor2 = new Corredor("Juan");
        Corredor corredor3 = new Corredor("Julymar");
        Corredor corredor4 = new Corredor("Maria");

        System.out.println("Estado Inicial de Junior: " + corredor1.getState());
        System.out.println("Estado Inicial de Juan: " + corredor2.getState());
        System.out.println("Estado Inicial de Julymar: " + corredor3.getState());
        System.out.println("Estado Inicial de Maria: "+  corredor4.getState());

        corredor1.start();
        corredor2.start();
        corredor3.start();
        corredor4.start();
        try{
            corredor1.join();
        
            corredor2.join();

            corredor3.join();
        
            corredor4.join();
        }catch(InterruptedException e){
            System.out.println("Interrupcion...");

        }
        System.out.println("Estado final de Junior: " + corredor1.getState());
        

        System.out.println("Estado final de Juan: " + corredor2.getState());
        

        System.out.println("Estado final de Julymar: " + corredor3.getState());
       

        System.out.println("Estado final de Maria:"+  corredor4.getState());
        
        
    }
}
