CREATE SCHEMA `produto` ;

USE produto;

CREATE TABLE Produto (
	id BIGINT NOT NULL AUTO_INCREMENT ,
	nome VARCHAR (255) NOT NULL ,
	preco DOUBLE NOT NULL ,
	PRIMARY KEY (id)
)
ENGINE = InnoDB;

INSERT INTO Produto (nome, preco) VALUES ('Caderno', 10.00);
INSERT INTO Produto (nome, preco) VALUES ('Caneta', 2.00);
INSERT INTO Produto (nome, preco) VALUES ('Borracha', 1.00);