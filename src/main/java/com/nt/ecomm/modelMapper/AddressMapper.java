package com.nt.ecomm.modelMapper;

import org.modelmapper.ModelMapper;

import com.nt.ecomm.dto.AddressDto;
import com.nt.ecomm.entities.Address;


public class AddressMapper {
	private static ModelMapper mapper=new ModelMapper();
	
	public static Address convertToEntity(AddressDto dto) {
		return mapper.map(dto, Address.class);
	}
	

	public static AddressDto convertToDto(Address address) {
		return mapper.map(address, AddressDto.class);
	}
}
