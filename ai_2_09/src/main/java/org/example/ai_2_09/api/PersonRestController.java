package org.example.ai_2_09.api;

import org.example.ai_2_09.model.Person;
import org.example.ai_2_09.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people  -> lista
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index}  -> jedna osoba
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(person);
    }

    // POST /api/people  -> dodawanie
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    // PUT /api/people/{index}  -> aktualizacja
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person person) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        personService.setPerson(index, person);
        return ResponseEntity.ok(person);
    }

    // DELETE /api/people/{index}  -> usuwanie
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        Person existing = personService.getPerson(index);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        personService.removePerson(index);
        return ResponseEntity.noContent().build();
    }
}
