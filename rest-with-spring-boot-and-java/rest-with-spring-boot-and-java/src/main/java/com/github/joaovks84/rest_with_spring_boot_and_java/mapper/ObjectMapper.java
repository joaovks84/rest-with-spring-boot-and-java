package com.github.joaovks84.rest_with_spring_boot_and_java.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

import java.util.ArrayList;
import java.util.List;

public class ObjectMapper {
    private static Mapper mapper = DozerBeanMapperBuilder.buildDefault();

    public static <O, D> D parseObject(O origin, Class<D> destination){
        return mapper.map(origin, destination); // Conveto da classe model person para personDTO
    } //Entity -> DTO

    public static <O, D> List<D> parseListObject(List<O> origin, Class<D> destination){
        List<D> destinationsObject = new ArrayList<D>(); //interar pela lista, criar uma lista temporaria
        for (Object o : origin) { //iterar sobre objetos = origin
            destinationsObject.add(mapper.map(o, destination));
        }
        return destinationsObject;
    }
}
