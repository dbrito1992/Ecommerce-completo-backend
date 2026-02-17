package br.com.nectweb.ecommercenw.DTOS;

import java.util.UUID;

import br.com.nectweb.ecommercenw.enums.StatusOrders;

public class OrderDTO {

	private UUID id;
	private Integer statusOrder;
	
	public OrderDTO() {}

	public OrderDTO(UUID id, Integer statusOrder) {
		super();
		this.id = id;
		this.statusOrder = statusOrder;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public StatusOrders getStatusOrder() {
		return StatusOrders.valueOf(statusOrder);
	}

	public void setStatusOrder(StatusOrders statusOrder) {
		this.statusOrder = statusOrder.getCode();
	}
}
