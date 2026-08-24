package com.example;

public class BuqueCarga extends Transporte{

    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores){

        super(idTransporte, combustible, capacidadCarga);
        
        this.cantidadContenedores = cantidadContenedores;
        
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto(){
        System.out.println("El buque con ID:"+this.getIdTransporte()+" está listo para la descarga.");
    }

    public void mostrarDatos(){
        super.mostrarDatos();

        double costoViaje = this.cantidadContenedores * 100.0;

        System.out.println("Costo de viaje: USD "+costoViaje);
    }
    

}
