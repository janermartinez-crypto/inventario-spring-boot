package com.sena.inventario.service;

import com.sena.inventario.model.Producto;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica del módulo de productos.
 */
@Service
public class ProductoService {

    private final List<Producto> listaProductos = new ArrayList<>();

    public void guardarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    public List<Producto> listarProductos() {
        return listaProductos;
    }

    public void eliminarProducto(Long id) {
        listaProductos.removeIf(producto -> producto.getId().equals(id));
    }
}