package com.example;

public class CamionDeReparto extends Transporte{

    private boolean tieneRefrigeracion;


    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion){

        super(idTransporte, combustible, capacidadCarga);

        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia){
        double combustibleGastado;
        if(this.tieneRefrigeracion){
            combustibleGastado = (distancia/10.0)*2;
        }
        else{
            combustibleGastado = distancia/10.0;
        }

        setCombustible(this.getCombustible() - combustibleGastado);
    }
    

}
