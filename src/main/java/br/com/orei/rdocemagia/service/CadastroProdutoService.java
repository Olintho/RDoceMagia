package br.com.orei.rdocemagia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.orei.rdocemagia.model.Produto;
import br.com.orei.rdocemagia.repository.Produtos;
import br.com.orei.rdocemagia.service.event.produto.ProdutoSalvoEvent;

@Service
public class CadastroProdutoService {

	@Autowired
	private Produtos produtos;
	
	@Autowired
	private ApplicationEventPublisher publisher;
	
	@Transactional
	public Produto salvar(Produto produto) {
		
		produtos.save(produto);
		
		publisher.publishEvent(new ProdutoSalvoEvent(produto));
		
		return produtos.saveAndFlush(produto);
		
	}

}
