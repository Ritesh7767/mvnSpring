package com.ritesh.hasRelation.service;

import com.ritesh.hasRelation.entity.Address;
import com.ritesh.hasRelation.entity.Person;
import com.ritesh.hasRelation.repository.AddressRepository;
import com.ritesh.hasRelation.repository.PersonRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;

    @Transactional
    public void saveEmployeeWithAddress(){

        Address address = new Address();
        address.setCity("Mumbai");
        address.setState("Maharashtra");
        address.setStreet("Virar Road");

        Person ritesh = new Person();
        ritesh.setName("ritesh");
        ritesh.setHobbie("riding");
        ritesh.setAddress(address);

//        personRepository.save(person);

        personRepository.save(ritesh);
    }

    public void printAllEmployees(){
        Iterable<Person> persons = personRepository.findAll();

        persons.forEach(person -> {
            System.out.println(person);
            if (person.getAddress() != null){
                System.out.println(person.getAddress());
            }
        });
    }

//    public Iterable<Person> findAll(){
//        return personRepository.findAll();
//    }
}
