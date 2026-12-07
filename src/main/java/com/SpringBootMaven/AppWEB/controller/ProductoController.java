package com.SpringBootMaven.AppWEB.controller;

// Recibe las peticiones del navegador.

/*
 * 
@Controller	Define un controlador web.
@GetMapping	Recibe peticiones GET.
@PostMapping	Recibe peticiones POST.
@PathVariable	Recoge un dato de la URL.
@ModelAttribute	Recoge los datos del formulario.
 */

/*
 * Ejemplo
 * @PostMapping("/guardar")

Cuando el formulario envía los datos mediante POST a /guardar, Spring ejecuta ese método.
 */

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import com.SpringBootMaven.AppWEB.model.Producto;
import com.SpringBootMaven.AppWEB.Repository.ProductoRepository;


@Controller
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    // READ: Mostrar productos
    @GetMapping("/CRUD")
    public String inicio(Model model) {

        model.addAttribute("productos", repository.findAll());

        model.addAttribute("producto", new Producto());

        return "indexCRUD";
    }

    // CREATE: Guardar producto
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {

        repository.save(producto);

        return "redirect:/";
    }

    // UPDATE: Mostrar producto para editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Producto producto = repository.findById(id).orElseThrow();

        model.addAttribute("producto", producto);

        model.addAttribute("productos", repository.findAll());

        return "indexCRUD";
    }

    // DELETE: Eliminar producto
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        repository.deleteById(id);

        return "redirect:/";
    }
}