package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.CorreiosDTO;
import br.com.nectweb.ecommercenw.entities.Correios;

public interface CorreiosInterface {
	
	public Correios updateCorreios(Correios obj, Correios entity);
	public CorreiosDTO responseCredencialDelete(Correios obj);
}
