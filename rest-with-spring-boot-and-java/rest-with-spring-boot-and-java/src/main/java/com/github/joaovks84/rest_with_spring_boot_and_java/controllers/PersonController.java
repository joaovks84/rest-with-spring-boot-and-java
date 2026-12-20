package com.github.joaovks84.rest_with_spring_boot_and_java.controllers;

import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v1.PersonDTO;
import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v2.PersonDTOV2;
import com.github.joaovks84.rest_with_spring_boot_and_java.service.PersonService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Person")
public class PersonController {
    @Autowired
    private PersonService service; //injecao de dependencia com @Service
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public PersonDTO findById(@PathVariable("id") Long id){
        return service.findById(id);
    }
    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonDTO> findAll(){
        return service.findAll();
    }
    @RequestMapping(method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PersonDTO createPerson (@RequestBody PersonDTO person){
        return service.create(person);
    }
    @RequestMapping(method = RequestMethod.PUT, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PersonDTO updatePerson (@RequestBody PersonDTO person){
        return service.update(person);
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deletePerson(@PathVariable Long id){
        service.delete(id);
    }
    @PostMapping(value = "/v2", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PersonDTOV2 createPersonV2 (@RequestBody PersonDTOV2 person){
        return service.createPersonV2(person);
    }
    @GetMapping(value = "/v2", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonDTOV2> findAllV2(){
        return service.findAllV2();
    }
}
