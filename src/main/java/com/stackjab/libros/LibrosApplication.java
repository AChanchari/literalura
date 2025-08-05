package com.stackjab.libros;
import com.stackjab.libros.principal.Principal;
import com.stackjab.libros.repository.AutorRepository;
import com.stackjab.libros.repository.LibroRepository;
import com.stackjab.libros.service.AutorService;
import com.stackjab.libros.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibrosApplication implements CommandLineRunner {

	private final Principal principal;

	@Autowired
	private LibroRepository libroRepository;

	@Autowired
	private AutorRepository autorRepository;

	@Autowired
	private LibroService libroService;

	@Autowired
	private AutorService autorService;

	public LibrosApplication(Principal principal){
		this.principal = principal;
	}

	public static void main(String[] args) {
		SpringApplication.run(LibrosApplication.class, args);
	}

	@Override

	public void run(String... args) throws Exception {
		Principal principal = new Principal(libroService, autorService,libroRepository , autorRepository);
		principal.mostrarMenu();
	}
}
