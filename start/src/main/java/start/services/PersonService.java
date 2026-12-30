package start.services;
import start.model.Person;

import java.util.List;

public interface PersonService {

    Person findById(String id);

    List<Person> findAll();
}
