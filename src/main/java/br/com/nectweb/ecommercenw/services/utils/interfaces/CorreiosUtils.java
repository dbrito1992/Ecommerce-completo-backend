package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.CorreiosDTO;
import br.com.nectweb.ecommercenw.entities.Correios;

@Service
public class CorreiosUtils implements CorreiosInterface {

	@Override
	public Correios updateCorreios(Correios obj, Correios entity) {
		obj.setCardPosting(entity.getCardPosting());
		obj.setCodeAccess(entity.getCodeAccess());
		obj.setUserName(entity.getUserName());
		obj.setId(entity.getId());
		return obj;
	}

	@Override
	public CorreiosDTO responseCredencialDelete(Correios obj) {
		CorreiosDTO cDto = new CorreiosDTO();
		cDto.setCardPosting(obj.getCardPosting());
		cDto.setCodeAccess(obj.getCodeAccess());
		cDto.setUserName(obj.getUserName());
		cDto.setId(obj.getId());
		return cDto;
	}

}
