package br.com.orei.rdocemagia.repository.helper.usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.orei.rdocemagia.model.Usuario;
import br.com.orei.rdocemagia.repository.filter.UsuarioFilter;

public interface UsuariosQueries {

	public Optional<Usuario> porEmailAtivo(String email);
	public Page<Usuario> filtrar(UsuarioFilter filtro, Pageable pageable);
	
	public List<String> permissoes(Usuario usuario);

}
