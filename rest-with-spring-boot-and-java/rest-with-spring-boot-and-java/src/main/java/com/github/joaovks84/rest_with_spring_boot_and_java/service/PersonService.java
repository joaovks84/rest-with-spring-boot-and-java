package com.github.joaovks84.rest_with_spring_boot_and_java.service;

import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v1.PersonDTO;
import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v2.PersonDTOV2;
import com.github.joaovks84.rest_with_spring_boot_and_java.exception.ResourceNotFoundException;
import static com.github.joaovks84.rest_with_spring_boot_and_java.mapper.ObjectMapper.parseListObject;
import static com.github.joaovks84.rest_with_spring_boot_and_java.mapper.ObjectMapper.parseObject;

import com.github.joaovks84.rest_with_spring_boot_and_java.mapper.custom.PersonMapper;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Person;
import com.github.joaovks84.rest_with_spring_boot_and_java.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service // Serve para injetar dependencia sem precisar contruir um objeto na classe
public class PersonService {
    private final AtomicLong counter = new AtomicLong();
    private Logger logger = LoggerFactory.getLogger(PersonService.class.getName());
    @Autowired
    PersonRepository repository;
    @Autowired
    PersonMapper personMapper;


    public List<PersonDTO> findAll(){
        logger.info("Finding all persons");

        return parseListObject(repository.findAll(), PersonDTO.class);
    }
    public PersonDTO findById(Long id){
        logger.info("Finding one person: " + id);

        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not records found for this id"));
        return parseObject(entity, PersonDTO.class);
    }
    public PersonDTO create(PersonDTO person){
        logger.info("Creating person: " + person);
        var entity = parseObject(person, Person.class);
        return parseObject(repository.save(entity), PersonDTO.class) ;
    }
    public PersonDTOV2 createPersonV2(PersonDTOV2 person){
        logger.info("Creating person: " + person);
        var entity = parseObject(person, Person.class);
        return personMapper.convertEntityToDTO(repository.save(entity));
    }
    public PersonDTO update(PersonDTO person){
        logger.info("Uptade person: " + person);
        Person entity = repository.findById(person.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Not records found for this id"));
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());


        return parseObject(repository.save(entity), PersonDTO.class) ;
    }
    public void delete(Long id){
        logger.info("Deleting person: " + id);
        Person entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not records found for this id"));
        repository.delete(entity);
    }
}
