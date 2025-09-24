package com.romo.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<ProductoElectrodomestico>();

    public void agregarProductos(ProductoElectrodomestico producto){
        listaDeProductos.add(producto);
    }

    public void mostarProductos(){
        for(ProductoElectrodomestico producto : listaDeProductos){
            producto.mostrarInformacion();
            System.out.println("---------x----------------");
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre){
        for(ProductoElectrodomestico producto : listaDeProductos){
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }
    
    public void realizarVenta(String nombre){
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Venta relizada: "+ nombre);
            }else{
                System.out.println("Producto " + nombre);
            }

        }
        else{
            System.out.println("producto no encontrado: "+ nombre);
        }
    }

}
