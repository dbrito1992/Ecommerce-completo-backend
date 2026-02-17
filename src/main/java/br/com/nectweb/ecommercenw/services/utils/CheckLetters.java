package br.com.nectweb.ecommercenw.services.utils;

import java.util.regex.Pattern;

public class CheckLetters {
	private String text;

	public CheckLetters(String text) {
		super();
		this.text = text;
	}
	
	public boolean CheckLettersForms() {
		String regex = "^[\\p{L}\\s\\d]+$";
		Pattern pattern = Pattern.compile(regex);
		
		boolean isTextOnlyLetters = pattern.matcher(this.text).matches();
		
		return isTextOnlyLetters;
	}
}
