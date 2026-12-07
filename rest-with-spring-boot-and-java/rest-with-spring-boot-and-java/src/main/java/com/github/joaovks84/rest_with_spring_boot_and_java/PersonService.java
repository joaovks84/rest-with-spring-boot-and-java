package com.github.joaovks84.rest_with_spring_boot_and_java;

import com.github.joaovks84.rest_with_spring_boot_and_java.controllers.PersonController;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service // Serve para injetar dependencia sem precisar contruir um objeto na classe
public class PersonService {
    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonService.class.getName());

    public List<Person> findAll(){
        logger.info("Finding all persons");
        List<Person> persons = new ArrayList<>();
        for(int i = 0; i < 8; i++){
            Person person = mockPerson(i);
            persons.add(person);
        }
        return persons;
    }
    public Person findById(String id){
        logger.info("Finding one person: " + id);

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Joao");
        person.setLastName("Viktor");
        person.setAddress("Rua Antonio Emidio loeps");
        person.setGender("Masculino");
        return person;
    }
    private Person mockPerson(int i) {
        Person person = new Person();

        person.setId(counter.incrementAndGet());
        person.setFirstName("First Name: " + i);
        person.setLastName("Last Name: " + i);
        person.setAddress("Address: " + i);
        if (i % 2 == 0) {
            person.setGender("Masculino");
        } else {
            person.setGender("Feminino");
        }
        return person;
    }
    public Person create(Person person){
        logger.info("Creating person: " + person);
        return person;
    }
    public Person update(Person person){
        logger.info("Uptade person: " + person);
        return person;
    }
    public void delete(String id){
        logger.info("Deleting person: " + id);
    }
}
