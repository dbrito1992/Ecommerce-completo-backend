package br.com.nectweb.ecommercenw.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.ShippingsRequestDTO;
import br.com.nectweb.ecommercenw.entities.Correios;
import br.com.nectweb.ecommercenw.entities.FreeShippingConfig;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.ShippingTax;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.ShippingTaxEnum;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.repositories.CorreiosRepository;
import br.com.nectweb.ecommercenw.repositories.FreeShippingConfigRepository;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;
import br.com.nectweb.ecommercenw.repositories.ShippingRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.OrderInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class ShippingTaxService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ShippingRepository shippingRepository;

	@Autowired
	private CorreiosRepository correiosRepository;
	
	@Autowired
	private FreeShippingConfigRepository freeConfigRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private OrderInterface orderInterface;

	public Order insert(UUID id, String token, ShippingTax shipping) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				Order order = orderRepository.getReferenceById(id);

				if (order.getUser().getId().equals(userPost.getId()) || userPost.getUserRole().equals(UserRole.ADMIN)) {
					double tax = orderInterface
							.ShippingTaxValue(ShippingTaxEnum.valueOf(shipping.getShipping().getCode()));

					ShippingTax shippingEntity = new ShippingTax(null, shipping.getShipping().getCode(), order, tax);

					shippingRepository.save(shippingEntity);

					order.setShippingTax(shippingEntity);

					order = orderRepository.save(order);

					return order;
				}
				throw new DBExceptions("Usuário não tem permissão.");

			} catch (DBExceptions e) {
				throw e;
			} catch (Exception e) {
				throw new DBExceptions("Pedido não existe.");

			}
		}

		return null;
	}

	public Order insertCorreios(UUID id, String token, double pricetotal) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				Order order = orderRepository.getReferenceById(id);

				if (order.getUser().getId().equals(userPost.getId()) || userPost.getUserRole().equals(UserRole.ADMIN)) {

					ShippingTax shippingEntity = new ShippingTax(null, ShippingTaxEnum.CORREIOS.getCode(), order,
							pricetotal);

					shippingRepository.save(shippingEntity);

					order.setShippingTax(shippingEntity);

					order = orderRepository.save(order);

					return order;
				}
				throw new DBExceptions("Usuário não tem permissão.");

			} catch (DBExceptions e) {
				throw e;
			} catch (Exception e) {
				throw new DBExceptions("Pedido não existe.");

			}
		}

		return null;
	}

	public List<ShippingsRequestDTO> getShippings(String token, UUID idOrder) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				List<Correios> correiosData = correiosRepository.findAll();

				List<ShippingsRequestDTO> list = new ArrayList<>();
				
				Optional<FreeShippingConfig> freeConfig = freeConfigRepository.findTopByOrderByIdAsc();
				
				Order order = orderRepository.findById(idOrder).orElseThrow(()->new DBExceptions("Pedido não existe!"));

				if(freeConfig.isPresent() && freeConfig.get().isFreeShippingEnabled() == true) {
					if (correiosData.size() > 0 && order.getTotalPrice() < freeConfig.get().getMinimumOrderValue().doubleValue()) {
						ShippingsRequestDTO s1 = new ShippingsRequestDTO(ShippingTaxEnum.CORREIOS.getCode(),
								ShippingTaxEnum.CORREIOS.getDescription());
						
						ShippingsRequestDTO s2 = new ShippingsRequestDTO(ShippingTaxEnum.PICKUP.getCode(),
								ShippingTaxEnum.PICKUP.getDescription());
						
						list.addAll(Arrays.asList(s1, s2));
						return list;
						
					} else {
						
						ShippingsRequestDTO s1 = new ShippingsRequestDTO(ShippingTaxEnum.SHIPPINGFREE.getCode(),
								ShippingTaxEnum.SHIPPINGFREE.getDescription());
						
						list.addAll(Arrays.asList(s1));
						return list;
					}
				}
				
				if (correiosData.size() > 0) {
					
					ShippingsRequestDTO s1 = new ShippingsRequestDTO(ShippingTaxEnum.CORREIOS.getCode(),
							ShippingTaxEnum.CORREIOS.getDescription());
					
					ShippingsRequestDTO s2 = new ShippingsRequestDTO(ShippingTaxEnum.PICKUP.getCode(),
							ShippingTaxEnum.PICKUP.getDescription());
					
					list.addAll(Arrays.asList(s1, s2));
					return list;
				} else {

					ShippingsRequestDTO s1 = new ShippingsRequestDTO(ShippingTaxEnum.TAXDEFAULT.getCode(),
							ShippingTaxEnum.TAXDEFAULT.getDescription());
					
					ShippingsRequestDTO s2 = new ShippingsRequestDTO(ShippingTaxEnum.PICKUP.getCode(),
							ShippingTaxEnum.PICKUP.getDescription());
					
					list.addAll(Arrays.asList(s1, s2));
					return list;
				}
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());

			}
		}
		return null;
	}
}
