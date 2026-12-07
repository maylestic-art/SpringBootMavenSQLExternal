package com.SpringBootMaven.AppWEB.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Import Model to send vars to HTML
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {

        return "index";

    }
    

    @GetMapping("/Thymeleaf")
    // Añadiremos parametros para enviar a HTML
    public String thymeleaf(Model model) {
    	
    	// Envio de variable al HTML
    	model.addAttribute("singerName", "Michael Jackson");
    	model.addAttribute("singerAge", 50);

        return "indexThymeleaf";
       

    }

}