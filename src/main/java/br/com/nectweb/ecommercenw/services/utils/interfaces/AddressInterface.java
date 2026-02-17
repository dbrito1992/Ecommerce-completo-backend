package br.com.nectweb.ecommercenw.services.utils.interfaces;

import br.com.nectweb.ecommercenw.DTOS.AddressDTO;
import br.com.nectweb.ecommercenw.DTOS.AddressOfStoreDTO;
import br.com.nectweb.ecommercenw.entities.Address;
import br.com.nectweb.ecommercenw.entities.AddressOfStore;

public interface AddressInterface {

	public AddressDTO convertDTO(Address obj);
	public AddressOfStoreDTO convertOfStoreDTO(AddressOfStore obj);
	public Address updateAddress(Address obj, Address entity);
	public AddressOfStore updateAddressOfStore(AddressOfStore obj, AddressOfStore entity);
}
