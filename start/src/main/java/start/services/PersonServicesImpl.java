package start.services;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

import start.model.Person;

@Service
public class PersonServicesImpl implements PersonService {

    private static final AtomicLong counter = new AtomicLong();
    private final Logger logger = Logger.getLogger(PersonServicesImpl.class.getName());

    public static Person mockPerson(int i) {

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Firstname " + i);
        person.setLastName("LastName " + i);
        person.setPhone(1234);
        person.setEmail("email " + i);
        person.setAddress("address " + i);
        person.setGender("Masc");

        return person;
    }

    @Override
    public Person findById(String id){
        logger.info("Find one Person");

        return mockPerson(1);
    }

    @Override
    public List<Person> findAll(){

        List<Person> persons = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            Person person = mockPerson(i);
            persons.add(person);
        }

        return persons;
    }
}
