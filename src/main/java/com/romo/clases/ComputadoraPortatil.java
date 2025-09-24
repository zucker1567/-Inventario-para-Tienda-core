package com.romo.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico{
    private String marca;
    private int memoriaRam;
    private String numeroSerie;

    public ComputadoraPortatil(String nombre , double precio, int cantidadDisponible, String marca, int memoriaRam, String numeroSerie){
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroSerie = numeroSerie;
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("marca: "+ marca +", ram: "+ memoriaRam+ "gb, serie: "+ numeroSerie);
    }


    
}
