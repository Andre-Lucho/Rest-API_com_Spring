package start.controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import start.services.PersonService;
import start.model.Person;


@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service){
        this.service = service;
    }

    @RequestMapping(value = "/{id}",
        method = RequestMethod.GET,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Person findById(
            @PathVariable("id") String id){
        return service.findById(id);
    }

    @GetMapping()
    public List<Person> findAll() {
        return service.findAll();
    }

}
