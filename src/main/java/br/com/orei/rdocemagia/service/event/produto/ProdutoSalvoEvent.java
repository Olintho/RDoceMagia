package br.com.orei.rdocemagia.service.event.produto;

import org.springframework.util.StringUtils;

import br.com.orei.rdocemagia.model.Produto;

public class ProdutoSalvoEvent {

	private Produto produto;

	public ProdutoSalvoEvent(Produto produto) {
		this.produto = produto;
	}

	public Produto getProduto() {
		return produto;
	}
	
	public boolean temFoto() {
		return !StringUtils.isEmpty(produto.getFoto());
	}
	
	
}
