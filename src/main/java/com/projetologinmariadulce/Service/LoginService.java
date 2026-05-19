package com.projetologinmariadulce.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.projetologinmariadulce.Entity.Login;
import com.projetologinmariadulce.Repository.LoginRepository;

@Service
public class LoginService {
	private final LoginRepository LoginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.LoginRepository = loginRepository;
	}

	public Login authenticate(String username, String password) {
		Login user = LoginRepository.findByUsername(username);
		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}

	public List<Login> buscarTodos() {
		return LoginRepository.findAll();
	}

	public Login buscarPorId(Long id) {
		Optional<Login> item = LoginRepository.findById(id);
		return item.orElse(null);
	}

	public Login salvar(Login login) {
		return LoginRepository.save(login);
	}

	public Login alterarLogin(Long id, Login alterarIE) {
		Optional<Login> existeLogin = LoginRepository.findById(id);
		if (existeLogin.isPresent()) {
			Login login = existeLogin.get();
			BeanUtils.copyProperties(alterarIE, login, "id");
			return LoginRepository.save(login);
		}
		return null;
	}

	public Boolean deletar(Long id) {
		Optional<Login> item = LoginRepository.findById(id);
		if (item.isPresent()) {
			LoginRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
