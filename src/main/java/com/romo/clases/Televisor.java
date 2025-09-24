package com.romo.clases;

public class Televisor extends ProductoElectrodomestico{
    //atributo
    private int tamañoPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamañoPantalla , String resolucion ){
        super(nombre, precio, cantidadDisponible);
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("pantalla: " + tamañoPantalla + " pulgadas, resolucion: "+ resolucion);
    }
}
