package start;

import org.springframework.stereotype.Service;
import start.model.Person;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    public Person findByID(String id){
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
