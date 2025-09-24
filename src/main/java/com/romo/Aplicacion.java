package com.romo;

import com.romo.clases.ComputadoraPortatil;
import com.romo.clases.Televisor;
import com.romo.clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv1 = new Televisor("samsung Smart tv 10kSUPER HD", 499.99, 5, 55, "10K");
        ComputadoraPortatil laptop1 = new ComputadoraPortatil("MSI GAMING", 600.99, 3, "MSI", 16, "D511112025x");

        tienda.agregarProductos(tv1);
        tienda.agregarProductos(laptop1);


        tienda.realizarVenta("samsung Smart tv 10kSUPER HD");
        tienda.realizarVenta("MSI GAMING");
        tienda.realizarVenta("MSI GAMING");
        tienda.realizarVenta("MSI GAMING");
        tienda.realizarVenta("MSI GAMING");
        tienda.realizarVenta("MSI GAMING");//agotado si dios quiere y todo salio bien
        
        System.out.println("\nInventario actual:");
        tienda.mostarProductos();
    }
}