package br.com.orei.rdocemagia.repository.helper.categoria;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.orei.rdocemagia.model.Categoria;
import br.com.orei.rdocemagia.repository.filter.CategoriaFilter;

public interface CategoriasQueries {

	public Page<Categoria> filtrar(CategoriaFilter filtro, Pageable pageable);
}
