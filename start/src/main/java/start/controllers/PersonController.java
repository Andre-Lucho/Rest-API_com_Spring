package start.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import start.PersonServices;
import start.model.Person;

@RestController
@RequestMapping("/person")
public class PersonController {

    /*
    private PersonServices service = new PersonServices();

    Forte acoplamento entre o Controller e o Service
    sem IoC(inversão de controle): PersonController é quem está controlando a intanciação de PersonServices
    e não mais o Spring


    @Autowired:
    Ainda com acoplamento Forte, mas com Injeção de Dependência(DI) == PersonServices
    IoC pelo Spring

    Abaixo - A DI é por Injeção por Campo(Field Injection)
    */

    @Autowired
    private PersonServices service;

    @RequestMapping(value = "/{id}",
        method = RequestMethod.GET,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Person findById(
            @PathVariable("id") String id){

        return service.findByID(id);
    }
}
