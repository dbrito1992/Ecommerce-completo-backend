package br.com.nectweb.ecommercenw.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.nectweb.ecommercenw.DTOS.InfinitePayDTO;
import br.com.nectweb.ecommercenw.DTOS.InfinitePayDataRequestDTO;
import br.com.nectweb.ecommercenw.DTOS.ItemsInfinitePayDataRequestDTO;
import br.com.nectweb.ecommercenw.DTOS.MsgPaymentInfinitePayRequestDTO;
import br.com.nectweb.ecommercenw.DTOS.PaymentResponseInfinitePayDTO;
import br.com.nectweb.ecommercenw.entities.InfinitePay;
import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.entities.OrderItems;
import br.com.nectweb.ecommercenw.entities.Payment;
import br.com.nectweb.ecommercenw.entities.User;
import br.com.nectweb.ecommercenw.enums.StatusOrders;
import br.com.nectweb.ecommercenw.exceptions.DBExceptions;
import br.com.nectweb.ecommercenw.exceptions.MsgInfinitePayExceptions;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;
import br.com.nectweb.ecommercenw.repositories.PaymentRepository;
import br.com.nectweb.ecommercenw.repositories.UserRepository;
import br.com.nectweb.ecommercenw.services.utils.interfaces.UserUtilsInterface;

@Service
public class InfinitePayService {

	private final RestTemplate restTemplate = new RestTemplate();

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private UserUtilsInterface userUtilsInterface;

	@Autowired
	private PaymentRepository paymentRepository;

	@Autowired
	private GmailApiServices gmailApiServices;

	@Value("${infinitepay.crendecial}")
	private String tag_infinitepay;

	@Value("${infinitepay.url-redirect}")
	private String url_redirect;

	@Value("${infinitepay.url-webhook}")
	private String url_webhook;

	public InfinitePayDTO generatePayment(String token, UUID idOrder) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Order order = orderRepository.findById(idOrder).orElseThrow(() -> new DBExceptions("Pedido não existe"));

			if (order.getUser().getId().equals(userPost.getId())) {
				InfinitePayDataRequestDTO iPDRDTO = new InfinitePayDataRequestDTO();

				List<ItemsInfinitePayDataRequestDTO> items = new ArrayList<>();

				for (OrderItems x : order.getOrderitems()) {
					items.add(new ItemsInfinitePayDataRequestDTO(x.getQuantity(),
							BigDecimal.valueOf(x.getProductOrder().getPrice()), x.getProductOrder().getName()));
				}

				iPDRDTO.setHandle(tag_infinitepay);
				iPDRDTO.setItems(items);
				iPDRDTO.setOrder_nsu(order.getId().toString());
				iPDRDTO.setRedirect_url(url_redirect);
				iPDRDTO.setWebhook_url(url_webhook);

				InfinitePayDTO result = sendPayment(iPDRDTO);

				return result;
			}
			throw new DBExceptions("Usuário não pertence a este pedido");
		}
		throw new DBExceptions("Token inválido");
	}

	public InfinitePayDTO sendPayment(InfinitePayDataRequestDTO requestData) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		try {
			HttpEntity<InfinitePayDataRequestDTO> entity = new HttpEntity<InfinitePayDataRequestDTO>(requestData,
					headers);
			ResponseEntity<InfinitePayDTO> resp = restTemplate.postForEntity(
					"https://api.infinitepay.io/invoices/public/checkout/links", entity, InfinitePayDTO.class);

			if (resp.getStatusCode() == HttpStatus.OK || resp.getStatusCode() == HttpStatus.CREATED) {
				return resp.getBody();
			} else {
				throw new DBExceptions("Erro na requisição: " + resp.getStatusCode());
			}
		} catch (Exception e) {
			throw new DBExceptions("Link de pagamento indisponivel no momento.");
		}
	}

	public Order responsePayment(String token, PaymentResponseInfinitePayDTO paymentReceive) {
		if (token != null && token.startsWith("Bearer ")) {
			token = token.substring(7);
			String user = userUtilsInterface.findByToken(token);
			User userPost = (User) userRepository.findByEmail(user);

			Order order = orderRepository.findById(UUID.fromString(paymentReceive.getOrder_nsu()))
					.orElseThrow(() -> new DBExceptions("Pedido não existe"));

			if (order.getUser().getId().equals(userPost.getId())) {

				order.setStatusOrder(StatusOrders.PENDINGPAYMENT);

				return orderRepository.save(order);

			}
			throw new DBExceptions("Usuário não pertence a este pedido");
		}
		throw new DBExceptions("Token inválido");
	}

	public MsgPaymentInfinitePayRequestDTO confirmPayment(InfinitePay obj) {
		Payment payment;
		Order order;

		order = orderRepository.findById(UUID.fromString(obj.getOrder_nsu()))
				.orElseThrow(() -> new MsgInfinitePayExceptions(false, "Pedido não encontrado"));
		payment = new InfinitePay(null, "approved", order, BigDecimal.valueOf(obj.getAmount().doubleValue()),
				obj.getPaidAmount(), obj.getInstallments(), obj.getCaptureMethod(), obj.getReceiptUrl(),
				obj.getTransactionNsu(), obj.getOrder_nsu());
		order.setStatusOrder(StatusOrders.PROCESSING);
		order.setPayment(payment);

		try {
			paymentRepository.save(payment);
			orderRepository.save(order);
			Map<String, Object> variables = new HashMap<>();
			variables.put("subject", "Boa noticia! Recebemos seu pagamento.");
			variables.put("message", "Obrigado pela sua compra! Aguarde atualizações...");
			variables.put("name", "Nome: " + order.getUser().getNameComplete());
			variables.put("email", "Email: " + order.getUser().getEmail());
			variables.put("orderId", "ID Pedido: " + order.getId());

			gmailApiServices.sendEmail(order.getUser().getEmail(), "Recebemos seu pagamento.", variables);

		} catch (DataIntegrityViolationException e) {
			System.out.println("Error de inserção!");
			throw new MsgInfinitePayExceptions(false, "Pedido não encontrado");
		} catch (Exception e) {
			System.out.println("Error na requesição: " + e.getLocalizedMessage());
			throw new MsgInfinitePayExceptions(false, "Pedido não encontrado");
		}
		return new MsgPaymentInfinitePayRequestDTO(true, null);
	}

}
