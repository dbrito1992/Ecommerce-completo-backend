package br.com.nectweb.ecommercenw.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;

public enum StatusInterestFreeInstallmentsEnum {
	
	STOPPED(1, "Stopped"),
	INPROGRESSING(2, "In Progressing");

	private int code;
	private String description;
	
	StatusInterestFreeInstallmentsEnum(int code, String description) {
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
	public static StatusInterestFreeInstallmentsEnum valueOf(int code) {
		for(StatusInterestFreeInstallmentsEnum value : StatusInterestFreeInstallmentsEnum.values()) {
			if(value.getCode() == code) {
				return value;
			}
		}
		throw new DBExceptions("Código inválido! " + code);
	}
}
