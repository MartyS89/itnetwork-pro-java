package cz.itnetwork.service;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.InvoiceStatisticDTO;
import cz.itnetwork.entity.InvoiceEntity;
import cz.itnetwork.entity.PersonEntity;
import cz.itnetwork.entity.repository.InvoiceRepository;
import cz.itnetwork.dto.mapper.InvoiceMapper;
import cz.itnetwork.entity.repository.PersonRepository;
import cz.itnetwork.entity.repository.specification.InvoiceSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;
import cz.itnetwork.entity.filter.InvoiceFilter;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for handling invoice-related operations.
 */
@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private InvoiceMapper invoiceMapper;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PersonService personService;

    /**
     * Adds a new invoice to the database.
     *
     * @param invoiceDTO The DTO representing the invoice to be added.
     * @return The DTO representing the added invoice.
     */
    @Override
    public InvoiceDTO addInvoice(InvoiceDTO invoiceDTO) {
        InvoiceEntity entity = invoiceMapper.toEntity(invoiceDTO);

        PersonEntity buyer = personService.fetchPersonById(invoiceDTO.getBuyer().getId());
        entity.setBuyer(buyer);
        PersonEntity seller = personService.fetchPersonById(invoiceDTO.getSeller().getId());
        entity.setSeller(seller);
        entity = invoiceRepository.save(entity);
        return invoiceMapper.toDTO(entity);
    }

    /**
     * Removes an invoice from the database.
     *
     * @param invoiceId The ID of the invoice to remove.
     */
    @Override
    public void removeInvoice(long invoiceId) {
        InvoiceEntity invoice = fetchInvoiceById(invoiceId);
        invoiceRepository.delete(invoice);
    }

    /**
     * Retrieves all invoices based on the specified filter.
     *
     * @param invoiceFilter The filter criteria for fetching invoices.
     * @return A list of invoices matching the filter criteria.
     */
    @Override
    public List<InvoiceDTO> getAll(InvoiceFilter invoiceFilter) {
        InvoiceSpecification invoiceSpecification = new InvoiceSpecification(invoiceFilter);
        return invoiceRepository.findAll(invoiceSpecification, PageRequest.of(0, invoiceFilter.getLimit()))
                .stream()
                .map(invoiceMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves an invoice by its ID.
     *
     * @param invoiceId The ID of the invoice to retrieve.
     * @return The DTO representing the retrieved invoice.
     */
    @Override
    public InvoiceDTO getInvoiceById(long invoiceId) {
        InvoiceEntity invoiceEntity = fetchInvoiceById(invoiceId);
        return invoiceMapper.toDTO(invoiceEntity);
    }

    /**
     * Retrieves statistics related to invoices.
     *
     * @return Statistics related to invoices.
     */
    @Override
    public InvoiceStatisticDTO getInvoiceStatistics() {
        return invoiceRepository.getInvoiceStatistics();
    }

    /**
     * Updates an existing invoice.
     *
     * @param invoiceId  The ID of the invoice to update.
     * @param invoiceDTO The updated information of the invoice.
     * @return The DTO representing the updated invoice.
     */
    @Override
    public InvoiceDTO updateInvoice(long invoiceId, InvoiceDTO invoiceDTO) {
        InvoiceEntity invoiceEntity = fetchInvoiceById(invoiceId);

        invoiceEntity.setBuyer(personService.fetchPersonById(invoiceDTO.getBuyer().getId()));
        invoiceEntity.setSeller(personService.fetchPersonById(invoiceDTO.getSeller().getId()));

        invoiceMapper.updateInvoiceEntity(invoiceDTO, invoiceEntity);

        invoiceRepository.save(invoiceEntity);

        return invoiceMapper.toDTO(invoiceEntity);
    }

    /**
     * Fetches an invoice by its ID.
     *
     * @param id The ID of the invoice to fetch.
     * @return The entity representing the fetched invoice.
     * @throws NotFoundException If the invoice with the given ID is not found in the database.
     */
    private InvoiceEntity fetchInvoiceById(long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Invoice with id " + id + " wasn't found in the database."));
    }
}


