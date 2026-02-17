package br.com.nectweb.ecommercenw.entities;

import java.math.BigDecimal;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonTypeName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_infinitepay")
@JsonTypeName("paymentinfinitepay")
public class InfinitePay extends Payment {
	private static final long serialVersionUID = 1L;
	
	private BigDecimal amount;
	@Column(name = "paid_amount")
	private Integer paidAmount;
	private Integer installments;
	@Column(name = "capture_method")
	private String captureMethod;
	@Column(name = "receipt_url")
	private String receiptUrl;
	@Column(name = "transaction_nsu")
	private String transactionNsu;
	private String order_nsu;
	
	public InfinitePay() {}

	public InfinitePay(UUID id, String status, Order order, BigDecimal amount, Integer paidAmount, Integer installments,
			String captureMethod, String receiptUrl, String transactionNsu, String order_nsu) {
		super(id, status, order);
		this.amount = amount;
		this.paidAmount = paidAmount;
		this.installments = installments;
		this.captureMethod = captureMethod;
		this.receiptUrl = receiptUrl;
		this.transactionNsu = transactionNsu;
		this.order_nsu = order_nsu;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Integer getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Integer paidAmount) {
		this.paidAmount = paidAmount;
	}

	public Integer getInstallments() {
		return installments;
	}

	public void setInstallments(Integer installments) {
		this.installments = installments;
	}

	public String getCaptureMethod() {
		return captureMethod;
	}

	public void setCaptureMethod(String captureMethod) {
		this.captureMethod = captureMethod;
	}

	public String getReceiptUrl() {
		return receiptUrl;
	}

	public void setReceiptUrl(String receiptUrl) {
		this.receiptUrl = receiptUrl;
	}

	public String getTransactionNsu() {
		return transactionNsu;
	}

	public void setTransactionNsu(String transactionNsu) {
		this.transactionNsu = transactionNsu;
	}

	public String getOrder_nsu() {
		return order_nsu;
	}

	public void setOrder_nsu(String order_nsu) {
		this.order_nsu = order_nsu;
	}
}
