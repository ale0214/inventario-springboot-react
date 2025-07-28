/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.parmapweb.inventario;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductoController {

    private List<Producto> productos = new ArrayList<>();

    @GetMapping("/")
    public String mostrarFormulario() {
        return "formulario";
    }

    @PostMapping("/agregar")
    public String agregarProducto(
            @RequestParam String nombre,
            @RequestParam int cantidad,
            @RequestParam double precio,
            Model model
    ) {
        Producto producto = new Producto(nombre, cantidad, precio);
        productos.add(producto);

        model.addAttribute("producto", producto);
        model.addAttribute("productos", productos);
        return "resultado";
    }
}
