package br.com.nectweb.ecommercenw.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;

public enum UserRole {

	ADMIN(1, "Admin"),
	CLIENT(2, "Client"),
	SELLER(3, "Seller"),
	MODERATOR(4, "Moderator");
	
	private int code;
	private String description;
	
	UserRole(int code, String description) {
		this.code = code;
		this.description = description;
	}

	@JsonValue
	public int getCode() {
		return code;
	}
	
	public String getDescription() {
		return description;
	}
	
	@JsonCreator
	public static UserRole valueOf(int code) {
		for(UserRole value : UserRole.values()) {
			if(value.getCode() == code) {
				return value;
			}
		}
		throw new DBExceptions("Código inválido!");
	}
}
