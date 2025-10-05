package com.ritesh.hasRelation.service;

import com.ritesh.hasRelation.entity.Address;
import com.ritesh.hasRelation.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;

    public void save(Address address){
        addressRepository.save(address);
    }

    public Iterable<Address> findAll(){
        return addressRepository.findAll();
    }
}
