package br.com.nectweb.ecommercenw.services;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.OrderDTO;
import br.com.nectweb.ecommercenw.entities.AttributesOptionsProducts;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.OrderItems;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.StatusOrders;
import br.com.nectweb.ecommercenw.enums.UserRole;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.AttributesOptionsProductsRepository;
import br.com.nectweb.ecommercenw.repositories.OrderItemsRepository;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.OrderInterface;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class OrderService {

	@Autowired
	private OrderRepository repository;

	@Autowired
	private OrderItemsRepository orderItemsRepository;

	@Autowired
	private AttributesOptionsProductsRepository attributesOptionsProductsRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private OrderInterface orderInterface;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	public Page<Order> findAll(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "createdAt"));
		return repository.findAll(pageable);
	}

	public Order findById(UUID id) {
		Optional<Order> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado!"));
	}

	public Order insert(Order obj, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				obj.setUser(userPost);
				obj.setStatusOrder(StatusOrders.INOPEN);
				

				for (Order x : userPost.getOrders()) {
					if (x.getStatusOrder() == StatusOrders.INOPEN) {
						Set<OrderItems> orderItemsList = obj.getOrderitems();
						x.getOrderitems().addAll(orderItemsList);
						
						if(x.getOrderitems().size() > 10) throw new DBExceptions("Apenas 10 produtos por pedidos");

						for (OrderItems item : orderItemsList) {
							if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
							Product produt = productRepository.findById(item.getProductOrder().getId())
									.orElseThrow(() -> new DBExceptions("Produto não existe."));
							item.setOrder(x);
							item.setProductOrder(produt);
							item.setSubTotal(item.getSubTotal());

							if (item.getAttributesOptionsProducts() != null) {
							    if (item.getAttributesOptionsProducts().getQuantity() < item.getQuantity()) {
							    	if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
							        throw new DBExceptions("Quantidade solicitada excede o estoque disponível para o atributo do produto.");
							    }
							} else if (item.getProductOrder() != null) {
							    if (item.getProductOrder().getQuantity() < item.getQuantity()) {
							    	if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
							        throw new DBExceptions("Quantidade solicitada excede o estoque disponível para o produto.");
							    }
							} else {
							    throw new DBExceptions("Informações do produto ou atributo estão ausentes.");
							}

							if (item.getAttributesOptionsProducts() != null) {
								AttributesOptionsProducts attributesOptionsProducts = attributesOptionsProductsRepository
										.findById(item.getAttributesOptionsProducts().getId())
										.orElseThrow(() -> new DBExceptions("Atributo não existe!"));
								item.setAttributesOptionsProducts(attributesOptionsProducts);
							}

							item.setProductOrder(produt);

							item = orderItemsRepository.save(item);
						}

						return repository.save(x);
					}
				}

				obj = repository.save(obj);

				for (OrderItems item : obj.getOrderitems()) {
					if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
					Product produt = productRepository.findById(item.getProductOrder().getId())
							.orElseThrow(() -> new DBExceptions("Produto não existe."));
					item.setOrder(obj);
					item.setProductOrder(produt);
					item.setSubTotal(item.getSubTotal());
					
					if (item.getAttributesOptionsProducts() != null) {
					    if (item.getAttributesOptionsProducts().getQuantity() < item.getQuantity()) {
					    	if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
					        throw new DBExceptions("Quantidade solicitada excede o estoque disponível para o atributo do produto.");
					    }
					} else if (item.getProductOrder() != null) {
					    if (item.getProductOrder().getQuantity() < item.getQuantity()) {
					    	if(item.getQuantity() > 20) throw new DBExceptions("Apenas 20 quantidade por produtos");
					        throw new DBExceptions("Quantidade solicitada excede o estoque disponível para o produto.");
					    }
					} else {
					    throw new DBExceptions("Informações do produto ou atributo estão ausentes.");
					}

					if (item.getAttributesOptionsProducts() != null) {
						AttributesOptionsProducts attributesOptionsProducts = attributesOptionsProductsRepository
								.findById(item.getAttributesOptionsProducts().getId())
								.orElseThrow(() -> new DBExceptions("Atributo não existe!"));
						item.setAttributesOptionsProducts(attributesOptionsProducts);
					}

					orderItemsRepository.save(item);
					return obj;
				}

			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());

			}

		}
		throw new DBExceptions("Token vazio!");
	}

	public Order update(UUID id, Order obj, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				Order order = repository.getReferenceById(id);

				if (userPost.getUserRole().equals(UserRole.SELLER) || userPost.getUserRole().equals(UserRole.ADMIN)) {
					order = orderInterface.updateOrder(obj, order);
					repository.save(order);
					return order;
				}
				throw new DBExceptions("Usuário não tem permissão.");

			} catch (DBExceptions e) {
				throw e;
			} catch (Exception e) {
				throw new DBExceptions(e.getMessage());

			}

		}
		throw new DBExceptions("Token vazio!");
	}

	public OrderDTO deleteById(UUID id, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				Order order = repository.getReferenceById(id);

				if (order.getUser().getId().equals(userPost.getId()) || userPost.getUserRole().equals(UserRole.ADMIN)) {
					OrderDTO obj = orderInterface.converteOrderDto(order);
					repository.deleteById(id);

					return obj;
				}
				throw new DBExceptions("Usuário não tem permissão.");

			} catch (DBExceptions e) {
				throw e;
			} catch (Exception e) {
				throw new DBExceptions("Pedido não existe.");

			}

		}
		throw new DBExceptions("Token vazio!");
	}

	public OrderDTO deleteItemById(UUID id, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			try {
				token = token.substring(7);
				String user = userUtilsInterface.findByToken(token);
				User userPost = (User) userRepository.findByEmail(user);
				OrderItems orderItems = orderItemsRepository.getReferenceById(id);

				if (orderItems.getOrder().getUser().getId().equals(userPost.getId())
						|| userPost.getUserRole().equals(UserRole.ADMIN)) {
					orderItemsRepository.deleteById(orderItems.getId());
					Order order = repository.getReferenceById(orderItems.getOrder().getId());
					if (order.getOrderitems().size() <= 0)
						repository.deleteById(order.getId());
					OrderDTO obj = orderInterface.converteOrderDto(order);
					return obj;
				}
				throw new DBExceptions("Usuário não tem permissão.");

			} catch (DBExceptions e) {
				throw e;
			} catch (Exception e) {
				throw new DBExceptions("Item não existe.");

			}

		}
		throw new DBExceptions("Token vazio!");
	}

}
