package br.com.nectweb.ecommercenw.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.nectweb.ecommercenw.DTOS.InfinitePayDTO;
import br.com.nectweb.ecommercenw.DTOS.MsgPaymentInfinitePayRequestDTO;
import br.com.nectweb.ecommercenw.DTOS.PaymentResponseInfinitePayDTO;
import br.com.nectweb.ecommercenw.entities.InfinitePay;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.services.InfinitePayService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping(value = "/infinitepay/")
public class InfinitePayController {

	@Autowired
	private InfinitePayService service;

	@PostMapping(value = "/{idOrder}")
	public ResponseEntity<InfinitePayDTO> generatePayment(@RequestHeader("Authorization") String token,
			@PathVariable UUID idOrder) {
		InfinitePayDTO obj = service.generatePayment(token, idOrder);
		return ResponseEntity.ok().body(obj);
	}
	
	@PostMapping(value = "/confirm")
	public ResponseEntity<MsgPaymentInfinitePayRequestDTO> confirmPayment(@RequestHeader("Authorization") String token,
			@RequestBody InfinitePay infinitepay) {
		MsgPaymentInfinitePayRequestDTO obj = service.confirmPayment(infinitepay);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping(value = "/obrigado")
	public ResponseEntity<Order> responsePayment(@RequestHeader("Authorization") String token,
			@ModelAttribute PaymentResponseInfinitePayDTO response) {
		Order obj = service.responsePayment(token, response);
		return ResponseEntity.ok().body(obj);
	}
}
