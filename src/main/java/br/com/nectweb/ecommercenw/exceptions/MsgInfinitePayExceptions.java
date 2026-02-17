package br.com.nectweb.ecommercenw.exceptions;

public class MsgInfinitePayExceptions extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	private final Boolean success;
	
	public MsgInfinitePayExceptions(Boolean success, String message) {
		super(message);
		this.success = success;
	}

	
	public Boolean getSuccess() {
        return success;
    }
}
