package com.example.lab5_20220851.controller;
import com.example.lab5_20220851.repository.*;
import com.example.lab5_20220851.entity.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class NavbarController {
/*
    // Inyección de repositorios
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final ComprobanteRepository comprobanteRepository;

    public NavbarController(ClienteRepository clienteRepository, ComprobanteRepository comprobanteRepository, ProductoRepository productoRepository) {
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
        this.comprobanteRepository = comprobanteRepository;
    }
*/
    // ── Listado ───────────────────────────────────────────────────────────────
    @GetMapping("/inicio")
    public String inicio(Model model) {
        return "home";
    }
/*
    @GetMapping("/clientes")
    public String clientes(Model model) {
        List<customer> clientes = clienteRepository.findAll();
        model.addAttribute("cliente", clientes);
        return "/clientes";
    }

    @GetMapping("/productos")
    public String productos(Model model) {
        List<product> productos = productoRepository.findAll();
        model.addAttribute("productos", productos);
        return "/productos";
    }

    @GetMapping("/comprobante")
    public String comprobantes(Model model) {
        List<invoice> comprobantes = comprobanteRepository.findAll();
        model.addAttribute("comprobantes", comprobantes);
        return "/comprobante";
    }
    /* ── Formulario Nuevo ─────────────────────────────────────────────────────
    @GetMapping("/nuevo")
    public String formularioNuevo(@ModelAttribute("libro") Libro libro, Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        return "libros/formulario";
    }
    */
}

