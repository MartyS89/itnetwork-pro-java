package cz.itnetwork.service;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.PersonDTO;
import cz.itnetwork.dto.PersonStatisticDTO;
import cz.itnetwork.entity.PersonEntity;

import java.util.List;

/**
 * The interface defining operations related to persons.
 */
public interface PersonService {

    /**
     * Creates a new person.
     *
     * @param personDTO The person to create.
     * @return The newly created person.
     */
    PersonDTO addPerson(PersonDTO personDTO);

    /**
     * Sets the hidden flag to true for the person with the specified ID.
     * If the person with the given ID is not found, the method silently fails.
     *
     * @param id The ID of the person to delete.
     */
    void removePerson(long id);

    /**
     * Retrieves all non-hidden persons.
     *
     * @return A list of all non-hidden persons.
     */
    List<PersonDTO> getAll();

    /**
     * Retrieves a person by their ID.
     *
     * @param id The ID of the person to retrieve.
     * @return The person with the specified ID.
     */
    PersonDTO getPersonById(long id);

    /**
     * Edits the information of an existing person.
     *
     * @param id         The ID of the person to edit.
     * @param personDTO  The updated information of the person.
     * @return The updated person.
     */
    PersonDTO editPerson(long id, PersonDTO personDTO);

    /**
     * Retrieves all purchases made by a person based on their identification number.
     *
     * @param identificationNumber The identification number of the buyer.
     * @return A list of purchases made by the buyer.
     */
    List<InvoiceDTO> getPurchases(String identificationNumber);

    /**
     * Retrieves all sales made by a person based on their identification number.
     *
     * @param identificationNumber The identification number of the seller.
     * @return A list of sales made by the seller.
     */
    List<InvoiceDTO> getSales(String identificationNumber);

    /**
     * Fetches a person by their ID.
     *
     * @param id The ID of the person to fetch.
     * @return The person with the specified ID.
     */
    PersonEntity fetchPersonById(long id);

    /**
     * Retrieves statistics about persons.
     *
     * @return A list of statistics about persons.
     */
    List<PersonStatisticDTO> getStatistics();
}