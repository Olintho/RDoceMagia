package br.com.orei.rdocemagia.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.orei.rdocemagia.model.Tag;
import br.com.orei.rdocemagia.repository.helper.tag.TagsQueries;

public interface Tags extends JpaRepository<Tag, Long>, TagsQueries {

	public Optional<Tag> findByDescricaoIgnoreCase(String descricao);

	
}
