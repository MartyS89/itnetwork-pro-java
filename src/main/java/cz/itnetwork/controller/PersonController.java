package cz.itnetwork.controller;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.PersonDTO;
import cz.itnetwork.dto.PersonStatisticDTO;
import cz.itnetwork.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller class for handling requests related to persons.
 */
@RestController
@RequestMapping("/api")
public class PersonController {

    @Autowired
    private PersonService personService;

    /**
     * Adds a new person.
     *
     * @param personDTO The DTO representing the person to add.
     * @return The DTO representing the newly added person.
     */
    @PostMapping("/persons")
    public PersonDTO addPerson(@RequestBody PersonDTO personDTO) {
        return  personService.addPerson(personDTO);
    }

    /**
     * Retrieves all persons.
     *
     * @return A list of DTOs representing all persons.
     */
    @GetMapping("/persons")
    public List<PersonDTO> getPersons() {
        return personService.getAll();
    }

    /**
     * Deletes a person.
     *
     * @param personId The ID of the person to delete.
     */
    @DeleteMapping("/persons/{personId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deletePerson(@PathVariable Long personId) {
        personService.removePerson(personId);
    }

    /**
     * Retrieves a person by ID.
     *
     * @param personId The ID of the person to retrieve.
     * @return The DTO representing the retrieved person.
     */
    @GetMapping("/persons/{personId}")
    public PersonDTO getPerson(@PathVariable Long personId) {
        return personService.getPersonById(personId);
    }

    /**
     * Updates a person.
     *
     * @param personId  The ID of the person to update.
     * @param personDTO The DTO representing the updated person information.
     * @return The DTO representing the updated person.
     */
    @PutMapping("/persons/{personId}")
    public PersonDTO updatePerson(@PathVariable Long personId, @RequestBody PersonDTO personDTO) {
        return personService.editPerson(personId, personDTO);
    }

    /**
     * Retrieves all purchases made by a person.
     *
     * @param identificationNumber The identification number of the person.
     * @return A list of DTOs representing the purchases made by the person.
     */
    @GetMapping("/identification/{identificationNumber}/purchases")
    public List<InvoiceDTO> getPurchases(@PathVariable String identificationNumber) {
        return personService.getPurchases(identificationNumber);
    }

    /**
     * Retrieves all sales made by a person.
     *
     * @param identificationNumber The identification number of the person.
     * @return A list of DTOs representing the sales made by the person.
     */
    @GetMapping("/identification/{identificationNumber}/sales")
    public List<InvoiceDTO> getSales(@PathVariable String identificationNumber) {
        return personService.getSales(identificationNumber);
    }

    /**
     * Retrieves statistics about persons.
     *
     * @return A list of DTOs representing the statistics.
     */
    @GetMapping("/persons/statistics")
    public List<PersonStatisticDTO> getStatistics() {
        return personService.getStatistics();
    }
}