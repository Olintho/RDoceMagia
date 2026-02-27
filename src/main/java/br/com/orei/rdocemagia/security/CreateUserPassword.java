package br.com.orei.rdocemagia.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class CreateUserPassword {

	public static void main(String[] args) {
	
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		System.out.println(encoder.encode("admin"));
	}
	
}
