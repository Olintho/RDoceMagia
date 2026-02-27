package br.com.orei.rdocemagia.repository.helper.tag;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.orei.rdocemagia.model.Tag;
import br.com.orei.rdocemagia.repository.filter.TagFilter;

public interface TagsQueries {

	public Page<Tag> filtrar(TagFilter filtro, Pageable pageable);
}
