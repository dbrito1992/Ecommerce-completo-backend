package br.com.nectweb.ecommercenw.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import br.com.nectweb.ecommercenw.exceptions.DBExceptions;

public enum StatusOrders {

	PROCESSING(1, "Processing"),
	INSEPARATION(2, "In sepration"),
	ONTHEWAY(3, "On the way"),
	DELIVERED(4, "Delivery"),
	ORDERRETURN(5, "Order return"),
	INOPEN(6, "In Open"),
	CANCELED(7, "Canceled"),
	PENDINGPAYMENT(8, "Pending payment");
	
	private int code;
	private String description;
	
	StatusOrders(int code, String description) {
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
	public static StatusOrders valueOf(int code) {
		for(StatusOrders value : StatusOrders.values()) {
			if(value.getCode() == code) {
				return value;
			}
		}
		throw new DBExceptions("Código inválido! " + code);
	}
}
