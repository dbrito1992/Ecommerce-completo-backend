package br.com.nectweb.ecommercenw.DTOS;

public class PaymentResponseInfinitePayDTO {

	private String receipt_url;
	private String order_nsu;
	private String slug;
	private String capture_method;
	private String transaction_nsu;
	
	public PaymentResponseInfinitePayDTO() {}

	public PaymentResponseInfinitePayDTO(String receipt_url, String order_nsu, String slug, String capture_method,
			String transaction_nsu) {
		super();
		this.receipt_url = receipt_url;
		this.order_nsu = order_nsu;
		this.slug = slug;
		this.capture_method = capture_method;
		this.transaction_nsu = transaction_nsu;
	}

	public String getReceipt_url() {
		return receipt_url;
	}

	public void setReceipt_url(String receipt_url) {
		this.receipt_url = receipt_url;
	}

	public String getOrder_nsu() {
		return order_nsu;
	}

	public void setOrder_nsu(String order_nsu) {
		this.order_nsu = order_nsu;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public String getCapture_method() {
		return capture_method;
	}

	public void setCapture_method(String capture_method) {
		this.capture_method = capture_method;
	}

	public String getTransaction_nsu() {
		return transaction_nsu;
	}

	public void setTransaction_nsu(String transaction_nsu) {
		this.transaction_nsu = transaction_nsu;
	}

}
