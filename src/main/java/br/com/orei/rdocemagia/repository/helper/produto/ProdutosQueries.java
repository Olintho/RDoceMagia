package br.com.orei.rdocemagia.repository.helper.produto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.orei.rdocemagia.model.Produto;
import br.com.orei.rdocemagia.repository.filter.ProdutoFilter;

public interface ProdutosQueries {

	public Long getMaxCodigoProduto();
	
	public Page<Produto> filtrar(ProdutoFilter filtro, Pageable pageable);

}
