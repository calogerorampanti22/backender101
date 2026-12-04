package com.example.demo.services;

import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class PeopleService {
    @Autowired
    private PersonDao personDao;
    @Autowired
    private ProfessionDao professionDao;

    public Person addNewPerson(Person person) {

        Optional<Profession> professionToAdd = professionDao.findById(person.getProfession().getId());
        // Se una professione con quel nome esiste già, imposto quella
        professionToAdd.ifPresent(person::setProfession);

        professionDao.createProfession(person.getProfession());
        return personDao.createPerson(person);
    }

    public List<Person> getAllPeople() {
        return personDao.findAllPeople();
    }

    public Person updatePerson(Person person) {
        Optional<Person> personToUpdate = personDao.findPersonById(person.getId());

        if (personToUpdate.isEmpty()) {
            return null;
        }

        if(StringUtils.hasText(person.getFirstName())) personToUpdate.get().setFirstName(person.getFirstName());
        if(StringUtils.hasText(person.getLastName())) personToUpdate.get().setLastName(person.getLastName());
        if(person.getAge() != null) personToUpdate.get().setAge(person.getAge());

        return personDao.updatePerson(personToUpdate.get());
    }

    public void deletePerson(Long personId) {
    if(!personDao.existsPersonById(personId)) {
        return;
    }

        personDao.deletePersonById(personId);
    }

    public Profession getProfessionByPersonFirstNameAndLastName(String firstName, String lastName) {
        Optional<Person> personToFind = personDao.findPersonByNames(firstName, lastName);
        return personToFind.map(Person::getProfession).orElse(null);

    }
}
