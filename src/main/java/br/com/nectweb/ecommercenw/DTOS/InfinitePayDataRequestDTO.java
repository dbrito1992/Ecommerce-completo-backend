package br.com.nectweb.ecommercenw.DTOS;

import java.util.ArrayList;
import java.util.List;

public class InfinitePayDataRequestDTO {

	private String handle;
	private String redirect_url;
	private String webhook_url;
	private String order_nsu;

	private List<ItemsInfinitePayDataRequestDTO> items = new ArrayList<>();

	public InfinitePayDataRequestDTO() {
	}

	public InfinitePayDataRequestDTO(String handle, String redirect_url, String webhook_url, String order_nsu) {
		super();
		this.handle = handle;
		this.redirect_url = redirect_url;
		this.webhook_url = webhook_url;
		this.order_nsu = order_nsu;
	}

	public String getHandle() {
		return handle;
	}

	public void setHandle(String handle) {
		this.handle = handle;
	}

	public String getRedirect_url() {
		return redirect_url;
	}

	public void setRedirect_url(String redirect_url) {
		this.redirect_url = redirect_url;
	}

	public String getWebhook_url() {
		return webhook_url;
	}

	public void setWebhook_url(String webhook_url) {
		this.webhook_url = webhook_url;
	}

	public String getOrder_nsu() {
		return order_nsu;
	}

	public void setOrder_nsu(String order_nsu) {
		this.order_nsu = order_nsu;
	}

	public List<ItemsInfinitePayDataRequestDTO> getItems() {
		return items;
	}

	public void setItems(List<ItemsInfinitePayDataRequestDTO> items) {
		this.items = items;
	}
}
