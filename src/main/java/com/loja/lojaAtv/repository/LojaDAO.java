/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.loja.lojaAtv.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.loja.lojaAtv.model.LojaBean;

/**
 *
 * @author Aluno
 */
public class LojaDAO {
    public List<LojaBean> lerTodos() {
        List<LojaBean> produtos = new ArrayList();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("select * from funcionario");
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                LojaBean prod = new LojaBean();
                prod.setId(rs.getInt("id"));
                prod.setNome(rs.getString("nome"));
                prod.setCategoria(rs.getString("categoria"));
                prod.setPreco(rs.getInt("preco"));
                prod.setEstoque(rs.getInt("estoque"));
                produtos.add(prod);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return produtos;
    }
}
