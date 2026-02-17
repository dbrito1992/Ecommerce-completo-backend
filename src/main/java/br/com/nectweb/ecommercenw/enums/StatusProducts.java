package br.com.nectweb.ecommercenw.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;

public enum StatusProducts {

	INSTOCK(1, "In Stock"),
	NOSTOCK(2, "No Stock"),
	DRAFT(3, "DRAFT");
	
	private int code;
	private String description;
	
	StatusProducts(int code, String description) {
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
	public static StatusProducts valueOf(int code) {
		for(StatusProducts value : StatusProducts.values()) {
			if(value.getCode() == code) {
				return value;
			}
		}
		throw new DBExceptions("Código inválido! " + code);
	}
}
