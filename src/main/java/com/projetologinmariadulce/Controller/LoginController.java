package com.projetologinmariadulce.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetologinmariadulce.Entity.Login;
import com.projetologinmariadulce.Service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {
	private final LoginService loginService;

	@PostMapping("/auth")
	public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
		Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

		if (authenticatedUser != null) {
			// Retorna 200 OK com os dados do usuário (sem a senha) se a autenticação for
			// bem-sucedida
			authenticatedUser.setPassword(null); // Nunca retorne a senha para o front-end
			return ResponseEntity.ok(authenticatedUser);
		}

		// Retorna 401 Unauthorized se as credenciais estiverem incorretas
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Login> buscarPorId(@PathVariable Long id) {
		Login login = loginService.buscarPorId(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping
	public ResponseEntity<List<Login>> buscarTodos() {
		List<Login> login = loginService.buscarTodos();
		return ResponseEntity.ok(login);
	}

	@PostMapping
	public ResponseEntity<Login> salvar(@RequestBody Login login) {
		Login salvarLogin = loginService.salvar(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvarLogin);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Login> alterarLogin(@PathVariable Long id, @RequestBody Login login) {
		Login atualizaLogin = loginService.alterarLogin(id, login);
		if (atualizaLogin != null) {
			return ResponseEntity.ok(atualizaLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		boolean apagar = loginService.deletar(id);
		if (apagar) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
