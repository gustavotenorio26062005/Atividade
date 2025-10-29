package br.edu.ifsp.exemplo.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.edu.ifsp.exemplo.models.Produto;

public class ProdutoRepository {
	
	
	public String save (Produto p) {
		
		try {
		
			System.out.println(" Abrindo conexão ... ");
			Connection conexao = ConnectionFactory.createConnection();
			
			String sql = "INSERT INTO Produto (nome, preco) " +
					"VALUES ('"+p.getNome()+"','"+p.getPreco()+"')";
			
			PreparedStatement comando = conexao.prepareStatement(sql);
			
			
			System.out.println(" Executando comando ... ");
			comando.execute();
			
			System.out.println(" Fechando conexão ... ");
			conexao.close();
			
			return ("Produto cadastrado com sucesso");
		
		} catch (SQLException e) {
			e.printStackTrace();
			return "Falha ao cadastrar produto";
		}
		
	}
	
}

