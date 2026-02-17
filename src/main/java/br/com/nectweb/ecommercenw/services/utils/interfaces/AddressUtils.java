package br.com.nectweb.ecommercenw.services.utils.interfaces;

import org.springframework.stereotype.Service;

import br.com.nectweb.ecommercenw.DTOS.AddressDTO;
import br.com.nectweb.ecommercenw.DTOS.AddressOfStoreDTO;
import br.com.nectweb.ecommercenw.entities.Address;
import br.com.nectweb.ecommercenw.entities.AddressOfStore;

@Service
public class AddressUtils implements AddressInterface {

	@Override
	public AddressDTO convertDTO(Address obj) {
		AddressDTO objDTO = new AddressDTO();
		objDTO.setId(obj.getId());
		objDTO.setCep(obj.getCep());
		objDTO.setCity(obj.getCity());
		objDTO.setCountry(obj.getCountry());
		objDTO.setNeighborhood(obj.getNeighborhood());
		objDTO.setNum(obj.getNum());
		objDTO.setStreet(obj.getStreet());
		return objDTO;
	}

	@Override
	public Address updateAddress(Address obj, Address entity) {
		obj.setCep(entity.getCep());
		obj.setCity(entity.getCity());
		obj.setCountry(entity.getCountry());
		obj.setDefaultAddress(entity.getIsDefaultAddress());
		obj.setNeighborhood(entity.getNeighborhood());
		obj.setNum(entity.getNum());
		obj.setStreet(entity.getStreet());
		return obj;
	}

	@Override
	public AddressOfStoreDTO convertOfStoreDTO(AddressOfStore obj) {
		AddressOfStoreDTO objDTO = new AddressOfStoreDTO();
		objDTO.setId(obj.getId());
		objDTO.setCep(obj.getCep());
		objDTO.setCity(obj.getCity());
		objDTO.setCountry(obj.getCountry());
		objDTO.setNeighborhood(obj.getNeighborhood());
		objDTO.setNum(obj.getNum());
		objDTO.setStreet(obj.getStreet());
		return objDTO;
	}

	@Override
	public AddressOfStore updateAddressOfStore(AddressOfStore obj, AddressOfStore entity) {
		obj.setCep(entity.getCep());
		obj.setCity(entity.getCity());
		obj.setCountry(entity.getCountry());
		obj.setNeighborhood(entity.getNeighborhood());
		obj.setNum(entity.getNum());
		obj.setStreet(entity.getStreet());
		return obj;
	}

}
