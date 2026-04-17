/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.loja.lojaAtv.service;

import com.loja.lojaAtv.model.LojaBean;
import com.loja.lojaAtv.repository.LojaDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class LojaService {
    
    @Autowired
    private LojaDAO repository;
    
    public List<LojaBean> lerTodos(){
        return repository.lerTodos();
    }
}
