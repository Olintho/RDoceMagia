package br.com.orei.rdocemagia.repository;

import java.util.List;
import java.util.Optional;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.orei.rdocemagia.model.Cidade;
import br.com.orei.rdocemagia.model.Estado;
import br.com.orei.rdocemagia.repository.helper.cidades.CidadesQueries;

public interface Cidades extends JpaRepository<Cidade, Long>, CidadesQueries{
	
	public List<Cidade> findByEstadoId(Long idEstado);

	public Optional<Cidade> findByNomeAndEstado(@NotBlank(message = "Nome é obrigatório") String nome,
			@NotNull(message = "Estado é obrigatório") Estado estado);

}
