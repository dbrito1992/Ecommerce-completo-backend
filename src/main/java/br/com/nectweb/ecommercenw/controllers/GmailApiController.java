package br.com.nectweb.ecommercenw.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.services.GmailApiServices;

@RestController
@RequestMapping(value = "/email/")
public class GmailApiController {

	@Autowired
	private GmailApiServices gmailApiServices;
	
	@GetMapping
	public  ResponseEntity<String> enanble(){
		Map<String, Object> variables = new HashMap<>();
		variables.put("subject", "Boa noticia! Seja bem vindo a sua loja");
		try {
			return ResponseEntity.ok(gmailApiServices.sendEmail("dihhbrito@hotmail.com", "Boa noticia! Seja bem vindo a sua loja", variables));
		} catch (Exception e) {
			return ResponseEntity.ok(e.getMessage());
		}
	}
}
