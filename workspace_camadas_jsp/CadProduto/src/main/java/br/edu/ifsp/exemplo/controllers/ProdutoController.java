package br.edu.ifsp.exemplo.controllers;

import javax.faces.bean.ManagedBean;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import br.edu.ifsp.exemplo.models.Produto;
import br.edu.ifsp.exemplo.services.ProdutoService;

import java.io.Serializable;

@SuppressWarnings("deprecation")
@ManagedBean 
public class ProdutoController implements Serializable {

    private static final long serialVersionUID = 1L;
    
    ProdutoService produtoService = new ProdutoService();

    private String nome;
    private double preco;
    
    public String save() {
        
    	Produto produto = new Produto();
    	produto.setNome(this.nome);
    	produto.setPreco(this.preco);
        
    	String mensage = produtoService.save(produto);

        FacesContext.getCurrentInstance().addMessage(mensage, new FacesMessage());

        // Retorna uma string que pode ser usada para navegação (aqui, recarrega a mesma página)
        return null; // ou "sucessoCadastro" se houvesse uma página de confirmação
    }

    // Metodos GET e SET
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

   
}