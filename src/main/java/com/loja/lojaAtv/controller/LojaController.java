/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.loja.lojaAtv.controller;

import java.util.List;
import com.loja.lojaAtv.model.LojaBean;
import com.loja.lojaAtv.service.LojaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class LojaController {
    
    @Autowired
    private LojaService service;
    
    @GetMapping ("/produtos")
    private String produtos (Model model){
        List<LojaBean> lista = service.lerTodos();
        model.addAttribute("lista",lista);
        return "produtos";
    }
    
}
