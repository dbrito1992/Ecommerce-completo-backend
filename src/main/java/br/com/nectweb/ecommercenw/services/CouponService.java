package br.com.nectweb.ecommercenw.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CouponDTO;
import br.com.nectweb.ecommercenw.entities.Category;
import br.com.nectweb.ecommercenw.entities.Coupon;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.Product;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.StatusOrders;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.ResourceNotFoundException;
import br.com.nectweb.ecommercenw.repositories.CategoryRepository;
import br.com.nectweb.ecommercenw.repositories.CouponRepository;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;
import br.com.nectweb.ecommercenw.repositories.ProductRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class CouponService {

	@Autowired
	private CouponRepository repository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	public Page<Coupon> findAll(int page, int size, Direction sortDirection) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, "code"));
		return repository.findAll(pageable);
	}

	public Coupon findById(UUID id) {
		Optional<Coupon> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
	}

	public List<Coupon> findByCouponClientId(String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);
			try {
				List<Coupon> cpc = repository.findByCouponClientId(userPost.getId());
				return cpc;
			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public Coupon insert(Coupon obj) {
		try {
			Coupon objStmt = new Coupon(null, obj.getCode(), obj.getDiscount(), obj.getValidaty(), obj.getMaxUsed());

			if (obj.getUsers() != null && !obj.getUsers().isEmpty()) {
				List<User> users = new ArrayList<>();
				for (User x : obj.getUsers()) {
					User user = userRepository.findById(x.getId())
							.orElseThrow(() -> new DBExceptions("Usuário não existe!"));
					user.getCoupons().add(objStmt);
					users.add(user);
				}
				objStmt.setUsers(users);
			}

			if (obj.getCategories() != null && !obj.getCategories().isEmpty()) {
				List<Category> categories = new ArrayList<>();
				for (Category x : obj.getCategories()) {
					Category category = categoryRepository.findById(x.getId())
							.orElseThrow(() -> new DBExceptions("Categoria não existe!"));
					category.getCoupons().add(objStmt);
					categories.add(category);
				}
				objStmt.setCategories(categories);
			}

			if (obj.getProducts() != null && !obj.getProducts().isEmpty()) {
				List<Product> products = new ArrayList<>();
				for (Product x : obj.getProducts()) {
					Product product = productRepository.findById(x.getId())
							.orElseThrow(() -> new DBExceptions("Produto não existe!"));
					product.getCoupons().add(objStmt);
					products.add(product);
				}
				objStmt.setProducts(products);
			}

			return repository.save(objStmt);

		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Cupom já existe!");
		} catch (Exception e) {
			throw new DBExceptions(e.getLocalizedMessage());
		}
	}

	public CouponDTO delete(UUID id) {

		try {
			Coupon cp = repository.getReferenceById(id);
			repository.delete(cp);
			CouponDTO cpdto = convertCouponDTO(cp);

			return cpdto;
		} catch (DataIntegrityViolationException e) {
			throw new DBExceptions("Cupom esta relacionado a algum pedido!");
		} catch (Exception e) {
			throw new DBExceptions("Há algo de errado ao excluir esse cupom. Talvez não exista mas!");
		}

	}

	private CouponDTO convertCouponDTO(Coupon cp) {
		CouponDTO cpDto = new CouponDTO();
		cpDto.setId(cp.getId());
		cpDto.setCode(cp.getCode());
		return cpDto;
	}

	public Coupon insertCouponInOrder(UUID idOrder, UUID idCoupon, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Order order = orderRepository.findById(idOrder).orElseThrow(() -> new DBExceptions("Pedido não existe!"));
			Coupon coupon = repository.findById(idCoupon).orElseThrow(() -> new DBExceptions("Cupom não existe!"));

			if (userPost.getId() != order.getUser().getId())
				throw new DBExceptions("Usuário não permitido!");
			
			if(order.getCoupon() != null) throw new DBExceptions("Só poder haver um cupom por pedido!");

			try {

				if (!coupon.getUsers().isEmpty()) {
					boolean userNotAllowed = coupon.getUsers().stream()
							.noneMatch(couponUser -> couponUser.getId().equals(order.getUser().getId()));
					if (userNotAllowed) {
						throw new DBExceptions("Este cupom não pode ser usado por esse usuário!");
					}
				}

				if (!coupon.getCategories().isEmpty()) {
					boolean categoryMismatch = order.getOrderitems().stream()
							.flatMap(item -> item.getProductOrder().getCategories().stream())
							.noneMatch(category -> coupon.getCategories().stream()
									.anyMatch(couponCategory -> couponCategory.getId().equals(category.getId())));
					if (categoryMismatch) {
						throw new DBExceptions("Este cupom só pode ser usado nas categorias permitidas!");
					}
				}

				if (!coupon.getProducts().isEmpty()) {
					boolean productMismatch = order.getOrderitems().stream().noneMatch(item -> coupon.getProducts()
							.stream().anyMatch(product -> product.getId().equals(item.getProductOrder().getId())));
					if (productMismatch) {
						throw new DBExceptions("Este cupom só pode ser usado nos produtos permitidos!");
					}
				}
				
				coupon.setOrders(Arrays.asList(order));
				
				Coupon couponSave = repository.save(coupon);
				
				return couponSave;

			} catch (Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
		}
		throw new DBExceptions("Token inválido");
	}

	public Coupon deleteCouponInOrder(UUID idOrder, UUID idCoupon, String token) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Order order = orderRepository.findById(idOrder).orElseThrow(() -> new DBExceptions("Pedido não existe!"));
			Coupon coupon = repository.findById(idCoupon).orElseThrow(() -> new DBExceptions("Cupom não existe!"));

			if (userPost.getId() != order.getUser().getId())
				throw new DBExceptions("Usuário não permitido!");
			
			if(order.getStatusOrder() != StatusOrders.INOPEN) {
				throw new DBExceptions("Pedido não pode mas ser alteraod!");
			}
			
			try {
				order.setCoupon(null);
				orderRepository.save(order);
				
				return coupon;
				
			}catch(Exception e) {
				throw new DBExceptions(e.getLocalizedMessage());
			}
			
		}
		throw new DBExceptions("Token inválido");
	}
}
