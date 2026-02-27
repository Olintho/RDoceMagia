package br.com.orei.rdocemagia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.orei.rdocemagia.model.Produto;
import br.com.orei.rdocemagia.repository.helper.produto.ProdutosQueries;

public interface Produtos extends JpaRepository<Produto, Long>, ProdutosQueries {

	
}
