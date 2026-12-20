package com.github.joaovks84.rest_with_spring_boot_and_java.mapper.custom;

import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v2.PersonDTOV2;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Person;
import org.springframework.stereotype.Service;

import java.util.Date;
@Service
public class PersonMapper {
    public PersonDTOV2 convertEntityToDTO(Person person){
        PersonDTOV2 dto = new PersonDTOV2();
        dto.setId(person.getId());
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());
        dto.setBirthDate(person.getBirthDate());
        dto.setGender(person.getGender());
        dto.setAddress(person.getAddress());

        return dto;
    }

    public Person convertDTOtoEntity(PersonDTOV2 person){
        Person entity = new Person();
        entity.setId(person.getId());
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setBirthDate(person.getBirthDate());
        entity.setGender(person.getGender());
        entity.setAddress(person.getAddress());

        return entity;
    }
}
