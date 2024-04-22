package cz.itnetwork.service;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.PersonDTO;
import cz.itnetwork.dto.PersonStatisticDTO;
import cz.itnetwork.dto.mapper.InvoiceMapper;
import cz.itnetwork.dto.mapper.PersonMapper;
import cz.itnetwork.entity.InvoiceEntity;
import cz.itnetwork.entity.PersonEntity;
import cz.itnetwork.entity.repository.InvoiceRepository;
import cz.itnetwork.entity.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * This class provides implementations for the operations defined in the PersonService interface.
 */
@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonMapper personMapper;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private InvoiceMapper invoiceMapper;

    @Autowired
    private InvoiceRepository invoiceRepository;

    /**
     * Adds a new person to the database.
     *
     * @param personDTO The DTO representing the person to be added.
     * @return The DTO representing the added person.
     */
    @Override
    public PersonDTO addPerson(PersonDTO personDTO) {
        PersonEntity entity = personMapper.toEntity(personDTO);
        entity = personRepository.save(entity);
        return personMapper.toDTO(entity);
    }

    /**
     * Marks a person as hidden in the database.
     *
     * @param personId The ID of the person to be marked as hidden.
     */
    @Override
    public void removePerson(long personId) {
        try {
            PersonEntity person = fetchPersonById(personId);
            person.setHidden(true);
            personRepository.save(person);
        } catch (NotFoundException ignored) {
            // The contract in the interface states that no exception is thrown if the entity is not found.
        }
    }

    /**
     * Retrieves all non-hidden persons from the database.
     *
     * @return A list of DTOs representing all non-hidden persons.
     */
    @Override
    public List<PersonDTO> getAll() {
        return personRepository.findByHidden(false)
                .stream()
                .map(personMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a person by their ID from the database.
     *
     * @param personId The ID of the person to retrieve.
     * @return The DTO representing the retrieved person.
     */
    @Override
    public PersonDTO getPersonById(long personId) {
        PersonEntity personEntity = fetchPersonById(personId);
        return personMapper.toDTO(personEntity);
    }

    /**
     * Marks an existing person as hidden and adds a new person with updated information.
     *
     * @param personId   The ID of the person to be updated.
     * @param personDTO  The DTO representing the updated information of the person.
     * @return The DTO representing the newly updated person.
     */
    @Override
    public PersonDTO editPerson(long personId, PersonDTO personDTO) {
        PersonEntity person = fetchPersonById(personId);
        person.setHidden(true);
        personRepository.save(person);
        return addPerson(personDTO);
    }

    /**
     * Retrieves all purchases made by a person based on their identification number.
     *
     * @param identificationNumber The identification number of the buyer.
     * @return A list of DTOs representing the purchases made by the buyer.
     */
    @Override
    public List<InvoiceDTO> getPurchases(String identificationNumber) {
        List<InvoiceEntity> invoiceEntities = invoiceRepository.findByBuyer_IdentificationNumber(identificationNumber);
        return invoiceMapper.toDTOs(invoiceEntities);
    }

    /**
     * Retrieves all sales made by a person based on their identification number.
     *
     * @param identificationNumber The identification number of the seller.
     * @return A list of DTOs representing the sales made by the seller.
     */
    @Override
    public List<InvoiceDTO> getSales(String identificationNumber) {
        List<InvoiceEntity> invoiceEntities = invoiceRepository.findBySeller_IdentificationNumber(identificationNumber);
        return invoiceMapper.toDTOs(invoiceEntities);
    }

    /**
     * Fetches a person by their ID from the database.
     *
     * @param id The ID of the person to fetch.
     * @return The entity representing the fetched person.
     * @throws NotFoundException If the person with the given ID is not found in the database.
     */
    @Override
    public PersonEntity fetchPersonById(long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Person with id " + id + " wasn't found in the database."));
    }

    /**
     * Retrieves statistics about persons from the database.
     *
     * @return A list of DTOs representing the statistics.
     */
    @Override
    public List<PersonStatisticDTO> getStatistics() {
        return personRepository.getStatistics();
    }
}