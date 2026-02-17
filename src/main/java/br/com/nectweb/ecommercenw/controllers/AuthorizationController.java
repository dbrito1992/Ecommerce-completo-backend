package br.com.nectweb.ecommercenw.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.AuthenticationDTO;
import br.com.nectweb.ecommercenw.DTOS.LoginDTO;
import br.com.nectweb.ecommercenw.DTOS.RegisterDTO;
import br.com.nectweb.ecommercenw.configsSecurity.services.BcryptPasswordService;
import br.com.nectweb.ecommercenw.configsSecurity.services.TokenService;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth/")
public class AuthorizationController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private TokenService tokenService;

	@Autowired
	private BcryptPasswordService bcryptPasswordService;

	@PostMapping("/login/")
	public ResponseEntity<LoginDTO> login(@RequestBody @Valid AuthenticationDTO data) {
		var authenticationToken = new UsernamePasswordAuthenticationToken(data.email(), data.password());
		try {
			var auth = this.authenticationManager.authenticate(authenticationToken);
			var token = tokenService.generateToken((User) auth.getPrincipal());

			return ResponseEntity.ok(new LoginDTO(token));
		} catch (AuthenticationException e) {
			throw new DBExceptions("Login inválido!");
		}
	}

	@PostMapping("/register/")
	public ResponseEntity<User> register(@RequestBody @Valid RegisterDTO data) {
		if (userRepository.findByEmail(data.email()) != null)
			return ResponseEntity.badRequest().build();

		User newUser = new User(null, data.email(), bcryptPasswordService.encondePass(data.password()), null, null,
				data.firstName(), data.lastName(), null, 2);
		User obj = userRepository.save(newUser);
		return ResponseEntity.ok().body(obj);
	}
}
