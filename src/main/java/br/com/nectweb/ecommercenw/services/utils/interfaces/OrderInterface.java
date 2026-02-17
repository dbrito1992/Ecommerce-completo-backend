package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.OrderDTO;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.enums.ShippingTaxEnum;

public interface OrderInterface {

	public double ShippingTaxValue(ShippingTaxEnum code);
	public OrderDTO converteOrderDto(Order order);
	public Order updateOrder(Order obj, Order order);
}
