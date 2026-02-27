package br.com.orei.rdocemagia.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.orei.rdocemagia.model.Categoria;
import br.com.orei.rdocemagia.repository.Categorias;
import br.com.orei.rdocemagia.service.exception.CategoriaJaCadastradaException;

@Service
public class CadastroCategoriaService {

	@Autowired
	private Categorias categorias;
	
	@Transactional
	public Categoria salvar(Categoria categoria) {
		Optional<Categoria> categoriaOptional = categorias.findByDescricaoIgnoreCase(categoria.getDescricao());
		if (categoriaOptional.isPresent()) {
			throw new CategoriaJaCadastradaException("Categoria já está cadastrada");
		}
		
		return categorias.saveAndFlush(categoria);
	}
}
