package start.services;

import org.springframework.stereotype.Service;
import start.model.Person;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServicesImpl implements PersonService {

    private final AtomicLong counter = new AtomicLong();
    private final Logger logger = Logger.getLogger(PersonServicesImpl.class.getName());

    @Override
    public Person findById(String id){
        logger.info("Find one Person");

        // Mock de Person em um BD
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("André");
        person.setLastName("Silva");
        person.setPhone(991531880);
        person.setEmail("andre@gmail.com");
        person.setAddress("Av. Montenegro");
        person.setGender("Masc");

        return person;
    }
}
