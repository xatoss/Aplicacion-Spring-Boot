package com.toni.clientes.controller;

import com.toni.clientes.model.Cliente;
import com.toni.clientes.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Set;

@Controller
public class ClientesController {

    @Autowired
    private ClienteService clienteService;


    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "index";
    }

    @GetMapping("/clientes")
    public String mostrarClientes(Model model) {
        Set<Cliente> clientes = clienteService.findAllClientes();
        model.addAttribute("clientes", clientes);

        return "clientes";
    }

    @PostMapping("/clientes/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        clienteService.saveClientes(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/clientes/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable long id, Model model) {
        Cliente cliente = clienteService.buscarClientePorId(id);
        model.addAttribute("cliente", cliente);
        return "index";
    }
    @GetMapping("/clientes/borrar/{id}")
    public String deleteClienteById(@PathVariable long id){

        clienteService.deleteClienteById(id);
        return "redirect:/clientes";
    }


}
