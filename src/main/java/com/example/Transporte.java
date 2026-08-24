package com.example;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;


    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = combustible;
        this.capacidadCarga = capacidadCarga;
    }

    public String getIdTransporte(){
        return this.idTransporte;
    }

    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }

    public double getCombustible(){
        return this.combustible;
    }

    public void setCombustible(double nivel) {

        if(nivel<0){
            this.combustible = 0;     
        }
        else if(nivel>100){
            this.combustible = 100;
        }
        else{
            this.combustible = nivel;
        }
    }

    public double getCapacidadCarga(){
        return this.capacidadCarga;
    }

    public void setCapacidadCarga (double carga){
        if(carga<0){
            System.out.println("La capacidad de carga no puede ser negativa");
        }
        else{
            this.capacidadCarga = carga;
        }
    }

    public void viajar(int distancia){
        double combustibleGastado = distancia /10.0;

        this.combustible -= combustibleGastado;
    }

    public void mostrarDatos(){
        System.out.println("****DATOS DEL TRANSPORTE****");
        System.out.println("ID: "+ this.idTransporte);
        System.out.println("Combustible disponible: "+this.combustible);
        System.out.println("Capacidad de carga: "+this.capacidadCarga+" kg");
    }
    
}
