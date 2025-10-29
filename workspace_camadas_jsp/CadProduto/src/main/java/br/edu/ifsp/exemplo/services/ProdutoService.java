package br.edu.ifsp.exemplo.services;

import br.edu.ifsp.exemplo.models.Produto;
import br.edu.ifsp.exemplo.repositories.ProdutoRepository;

public class ProdutoService {
	
	ProdutoRepository produtoRepository = new ProdutoRepository();
	
	public String save(Produto p) {
        
		// **EXEMPLO DE LÓGICA DE NEGÓCIO:**
        if (p.getPreco() <= 0) {
            return "Preço do produto deve ser positivo.";
        }
        if (p.getNome() == null || p.getNome().trim().isEmpty()) {
            return "Nome do produto não pode ser vazio.";
        }
        // Outras validações, regras de negócio, etc.

        String mensage = produtoRepository.save(p); // Chama a camada de persistência
        
        return mensage;
    }

}
