package br.com.orei.rdocemagia.controller.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.orei.rdocemagia.service.exception.CategoriaJaCadastradaException;

@ControllerAdvice
public class ControllerAdviceExceptionHandler {
	
	@ExceptionHandler(CategoriaJaCadastradaException.class)
	public ResponseEntity<String> handleCategoriaJaCadastradaException(CategoriaJaCadastradaException e) {
		
		System.out.println("Disparou o controlle adivce");
		return ResponseEntity.badRequest().body(e.getMessage());
		
	}

}
