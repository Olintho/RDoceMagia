package br.com.orei.rdocemagia.service;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import br.com.orei.rdocemagia.model.Usuario;
import br.com.orei.rdocemagia.repository.Usuarios;
import br.com.orei.rdocemagia.service.exception.EmailJaCadastradoException;
import br.com.orei.rdocemagia.service.exception.SenhaObrigatoriaUsuarioException;

@Service
public class CadastroUsuarioService {
	
	@Autowired
	private Usuarios usuarios;
	
//	@Autowired
//	private PasswordEncoder passwordEncoder;

	@Transactional
	public void salvar(Usuario usuario) {
		
		Optional<Usuario> emailJaExistente = usuarios.findByEmail(usuario.getEmail());
		
		if (emailJaExistente.isPresent()) {
			throw new EmailJaCadastradoException("E-mail já cadastrado.");
		}
		
		if (usuario.isNovo() && StringUtils.isEmpty(usuario.getSenha())) {
			throw new SenhaObrigatoriaUsuarioException("Informe uma senha: Dado obrigatório.");
		}
		
		if (usuario.isNovo()) {
//			 usuario.setSenha(this.passwordEncoder.encode(usuario.getSenha()));
		}
		
		
		usuarios.save(usuario);
		
	}

}
