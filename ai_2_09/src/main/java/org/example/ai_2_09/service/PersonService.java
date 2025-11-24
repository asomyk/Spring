package org.example.ai_2_09.service;
import jakarta.annotation.PostConstruct;
import org.example.ai_2_09.model.Person;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class PersonService {
    private final List<Person> people = new ArrayList<>();
    @PostConstruct
    public void init() {
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }
    public List<Person> getPeople() {
        return people;
    }
    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        return people.get(index);
    }
    public void addPerson(Person person) {
        people.add(person);
    }
    public void setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
        }
    }
    public void removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
        }
    }
}
