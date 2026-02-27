package br.com.orei.rdocemagia.service;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.orei.rdocemagia.model.Cidade;
import br.com.orei.rdocemagia.repository.Cidades;
import br.com.orei.rdocemagia.service.exception.CidadeJaCadastradaException;

@Service
public class CadastroCidadeService {
	
	@Autowired
	private Cidades cidades;
	
	@Transactional
	public void salvar(Cidade cidade) {
		
		System.out.println(cidade.getNome() + " - " + cidade.getEstado());
		
		Optional<Cidade> cidadeExistente = cidades.findByNomeAndEstado(cidade.getNome(), cidade.getEstado());
		if (cidadeExistente.isPresent()) {
			throw new CidadeJaCadastradaException("Nome da cidade já está cadastrado");
		}
		
		cidades.save(cidade);
	}

	
	
}
