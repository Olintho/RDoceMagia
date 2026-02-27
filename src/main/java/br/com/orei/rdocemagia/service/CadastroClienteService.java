package br.com.orei.rdocemagia.service;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.orei.rdocemagia.model.Cliente;
import br.com.orei.rdocemagia.repository.Clientes;
import br.com.orei.rdocemagia.service.exception.CpfCnpjJaCadastradoException;
import br.com.orei.rdocemagia.service.exception.EmailJaCadastradoException;

@Service
public class CadastroClienteService {
	
	@Autowired
	private Clientes clientes;
	

	@Transactional
	public void salvar(Cliente cliente) {
		
		Optional<Cliente> clienteExistente = clientes.findByCpfOuCnpj(cliente.getCpfOuCnpjSemFormatacao());
		if (clienteExistente.isPresent()) {
			throw new CpfCnpjJaCadastradoException("CPF/CNPJ já cadastrado.");
		}

		Optional<Cliente> emailJaExistente = clientes.findByEmail(cliente.getEmail());
		if (emailJaExistente.isPresent()) {
			throw new EmailJaCadastradoException("E-mail já cadastrado.");
		}
		
		clientes.save(cliente);
	}
	
}
