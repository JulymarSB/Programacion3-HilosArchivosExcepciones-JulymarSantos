package Ejercicio1;
class Descarga extends Thread {

    private String nombreArchivo;

    public Descarga (String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public void run(){
        System.out.println("Iniciando descarga de " + nombreArchivo);
        for(int i = 0; i <= 100; i +=20){
            System.out.println(nombreArchivo +" " + i + "%");
            try{
            Thread.sleep(2000);
            } catch (InterruptedException e){
                System.out.println("La descarga fue interrumpida");
            }
        }
        System.out.println(nombreArchivo + "Completado...");
    }
}