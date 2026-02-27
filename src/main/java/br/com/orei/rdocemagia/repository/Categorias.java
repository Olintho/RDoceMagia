package br.com.orei.rdocemagia.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.orei.rdocemagia.model.Categoria;
import br.com.orei.rdocemagia.repository.helper.categoria.CategoriasQueries;

public interface Categorias extends JpaRepository<Categoria, Long>, CategoriasQueries {

	public Optional<Categoria> findByDescricaoIgnoreCase(String descricao);

}
