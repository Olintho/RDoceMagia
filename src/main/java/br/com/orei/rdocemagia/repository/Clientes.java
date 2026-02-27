package br.com.orei.rdocemagia.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.orei.rdocemagia.model.Cliente;
import br.com.orei.rdocemagia.repository.helper.cliente.ClientesQueries;

public interface Clientes extends JpaRepository<Cliente, Long>, ClientesQueries{

	public Optional<Cliente> findByCpfOuCnpj(String cpfOuCnpj);

	public Optional<Cliente> findByEmail(String email);

}
