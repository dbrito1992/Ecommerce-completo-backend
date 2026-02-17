package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.OrderDTO;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.enums.ShippingTaxEnum;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.TaxDefaultStoreShippingRepository;

@Service
public class OrderUtils implements OrderInterface {
	
	@Autowired
	private TaxDefaultStoreShippingRepository defaultStoreShippingRepository;

	@Override
	public double ShippingTaxValue(ShippingTaxEnum tax) {
		if(tax.equals(ShippingTaxEnum.TAXDEFAULT)) {
			return defaultStoreShippingRepository.findTopByOrderByIdAsc()
	                .map(t -> t.getTaxValue().doubleValue())
	                .orElse(0.0);
		}else if(tax.equals(ShippingTaxEnum.PICKUP)) {
			return 0.0;
		}
		else if(tax.equals(ShippingTaxEnum.SHIPPINGFREE)) {
			return 0.0;
		}
		throw new DBExceptions("Código inválido!");
	}
	
	@Override
	public OrderDTO converteOrderDto(Order order) {
		OrderDTO obj = new OrderDTO();
		obj.setId(order.getId());
		obj.setStatusOrder(order.getStatusOrder());
		
		return obj;
	}
	
	@Override
	public Order updateOrder(Order obj, Order order) {
		order.setOrderitems(obj.getOrderitems());
		order.setStatusOrder(obj.getStatusOrder());
		order.setShippingTax(obj.getShippingTax());
		return obj;
	}

}
