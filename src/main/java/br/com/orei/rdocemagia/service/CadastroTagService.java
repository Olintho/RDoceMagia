package br.com.orei.rdocemagia.service;

import java.util.Optional;

import javax.persistence.PersistenceException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.orei.rdocemagia.model.Tag;
import br.com.orei.rdocemagia.repository.Tags;
import br.com.orei.rdocemagia.service.exception.ImpossivelExcluirEntidadeException;
import br.com.orei.rdocemagia.service.exception.TagJaCadastradaException;

@Service
public class CadastroTagService {

	@Autowired
	private Tags tags;
	
	@Transactional
	public Tag salvar(Tag tag) {
		Optional<Tag> tagOptional = tags.findByDescricaoIgnoreCase(tag.getDescricao());
		if (tagOptional.isPresent()) {
			throw new TagJaCadastradaException("Tag já está cadastrada");
		}
		
		return tags.saveAndFlush(tag);
	}
	
	
	@Transactional
	public void excluir(Long id) {
		try {
			
			tags.deleteById(id);
			tags.flush();
		} catch (PersistenceException e) {
			throw new ImpossivelExcluirEntidadeException("Impossível apagar esta tag. Já está em uso em algum cadastro.");
			
		}
	}
	
}
