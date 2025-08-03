/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.parmapweb.inventario;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ProductoController {

    private List<Producto> productos = new ArrayList<>();

    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        return productos;
    }

    @PostMapping("/agregar")
    public Producto agregarProducto(@RequestBody Producto producto) {
        productos.add(producto);
        return producto;
    }
}
