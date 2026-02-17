package br.com.nectweb.ecommercenw.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;

public enum ShippingTaxEnum {
	
	PICKUP(1, "Pick up at the location"),
	TAXDEFAULT(2, "Tax default shipping"),
	SHIPPINGFREE(3, "Shipping Free"),
	CORREIOS(4, "Correios");

	private int code;
	private String description;
	
	ShippingTaxEnum(int code, String description) {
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
	public static ShippingTaxEnum valueOf(int code) {
		for(ShippingTaxEnum value : ShippingTaxEnum.values()) {
			if(value.getCode() == code) {
				return value;
			}
		}
		throw new DBExceptions("Código inválido! " + code);
	}
}
