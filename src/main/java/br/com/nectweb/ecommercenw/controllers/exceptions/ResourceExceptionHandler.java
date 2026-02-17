package br.com.nectweb.ecommercenw.controllers.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.MsgInfinitePayExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceErrorInternalServerException;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.exceptions.TokenExpiredExceptions;
import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ResourceExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<StandardError> requestNotFound(ResourceNotFoundException e, HttpServletRequest request) {
		String error = "Recurso não encontrado.";
		HttpStatus status = HttpStatus.NOT_FOUND;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}

	@ExceptionHandler(DBExceptions.class)
	public ResponseEntity<StandardError> database(DBExceptions e, HttpServletRequest request) {
		String error = "Solicitação Proibida.";
		HttpStatus status = HttpStatus.BAD_REQUEST;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}
	
	@ExceptionHandler(MsgInfinitePayExceptions.class)
	public ResponseEntity<StandardError> infinitePayException(MsgInfinitePayExceptions e, HttpServletRequest request) {
		String error = "Solicitação Proibida.";
		HttpStatus status = HttpStatus.BAD_REQUEST;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}

	@ExceptionHandler(ResourceErrorInternalServerException.class)
	public ResponseEntity<StandardError> erroServer(ResourceErrorInternalServerException e,
			HttpServletRequest request) {
		String error = "Algum problema foi encontrado no servidor. Não se preocupe, um de nossos especialistas vai corrigir!";
		HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}

	@ExceptionHandler(TokenExpiredExceptions.class)
	public ResponseEntity<StandardError> tokenExpired(TokenExpiredExceptions e, HttpServletRequest request) {
		String error = "Token Expirado.";
		HttpStatus status = HttpStatus.UNAUTHORIZED;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}

	@ExceptionHandler(MaxUploadSizeExceededException.class)
	public ResponseEntity<StandardError> handleMaxSizeException(MaxUploadSizeExceededException e, HttpServletRequest request) {
		String error = "Excedeu 5mb. Imagem muito grande!";
		HttpStatus status = HttpStatus.PAYLOAD_TOO_LARGE;
		StandardError err = new StandardError(Instant.now(), status.value(), e.getMessage(), request.getRequestURI(),
				error);
		return ResponseEntity.status(status).body(err);
	}
}
