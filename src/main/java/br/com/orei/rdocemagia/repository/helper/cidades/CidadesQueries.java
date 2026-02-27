package br.com.orei.rdocemagia.repository.helper.cidades;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.orei.rdocemagia.model.Cidade;
import br.com.orei.rdocemagia.repository.filter.CidadeFilter;

public interface CidadesQueries {

	public Page<Cidade> filtrar(CidadeFilter filtro, Pageable pageable);
}
