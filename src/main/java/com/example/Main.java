package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        CamionDeReparto sCamion1 = new CamionDeReparto("C101", 100.0, 1000.0, true);
        BuqueCarga sBuque1 = new BuqueCarga("B101", 100.0, 2000.0, 50);

        sCamion1.mostrarDatos();
        System.out.println();
        sBuque1.mostrarDatos();

        //sCamion1.setCombustible(-20);
        //System.out.println(sCamion1.getCombustible());

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(sCamion1);
        flota.add(sBuque1);

        for(Transporte t : flota){
            t.viajar(100);
        }

        sCamion1.mostrarDatos();
        System.out.println();
        sBuque1.mostrarDatos();
    }
}