package br.com.orei.rdocemagia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

import br.com.orei.rdocemagia.storage.FotoStorage;
import br.com.orei.rdocemagia.storage.local.FotoStorageLocal;

@SpringBootApplication
@EnableCaching
public class RDoceMagiaApplication {

	public static void main(String[] args) {
		SpringApplication.run(RDoceMagiaApplication.class, args);
	}
	@Bean
	public FotoStorage FotoStorage() {
		return new FotoStorageLocal();
	}

}
