package br.com.nectweb.ecommercenw.services.utils;

public class CheckDocumentsCPFOrCNPJ {

	public boolean isValidDocumentCPFOrCNPJ(String documento) {
		documento = documento.replaceAll("[^\\d]", "");

		if (documento.length() == 11) {
			return isValidCPF(documento);
		} else if (documento.length() == 14) {
			return isValidCNPJ(documento);
		}
		return false;
	}

	public static boolean isValidCPF(String cpf) {
		if (cpf.matches("(\\d)\\1{10}")) { 
			return false;
		}

		try {
			int[] digitos = new int[11];
			for (int i = 0; i < 11; i++) {
				digitos[i] = Integer.parseInt(cpf.substring(i, i + 1));
			}

			int soma = 0;
			for (int i = 0; i < 9; i++) {
				soma += digitos[i] * (10 - i);
			}
			int primeiroDigito = 11 - (soma % 11);
			if (primeiroDigito >= 10) {
				primeiroDigito = 0;
			}

			soma = 0;
			for (int i = 0; i < 10; i++) {
				soma += digitos[i] * (11 - i);
			}
			int segundoDigito = 11 - (soma % 11);
			if (segundoDigito >= 10) {
				segundoDigito = 0;
			}

			return (primeiroDigito == digitos[9] && segundoDigito == digitos[10]);
		} catch (NumberFormatException e) {
			return false;
		}
	}

	public static boolean isValidCNPJ(String cnpj) {
		if (cnpj.matches("(\\d)\\1{13}")) {
			return false;
		}

		try {
			int[] digitos = new int[14];
			for (int i = 0; i < 14; i++) {
				digitos[i] = Integer.parseInt(cnpj.substring(i, i + 1));
			}

			int soma = 0;
			int[] peso1 = { 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };
			for (int i = 0; i < 12; i++) {
				soma += digitos[i] * peso1[i];
			}
			int primeiroDigito = 11 - (soma % 11);
			if (primeiroDigito >= 10) {
				primeiroDigito = 0;
			}

			soma = 0;
			int[] peso2 = { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };
			for (int i = 0; i < 13; i++) {
				soma += digitos[i] * peso2[i];
			}
			int segundoDigito = 11 - (soma % 11);
			if (segundoDigito >= 10) {
				segundoDigito = 0;
			}

			return (primeiroDigito == digitos[12] && segundoDigito == digitos[13]);
		} catch (NumberFormatException e) {
			return false;
		}
	}
}
