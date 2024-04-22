package cz.itnetwork.controller;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.InvoiceStatisticDTO;
import cz.itnetwork.entity.filter.InvoiceFilter;
import cz.itnetwork.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller class for handling requests related to invoices.
 */
@RestController
@RequestMapping("/api")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    /**
     * Adds a new invoice.
     *
     * @param invoiceDTO The DTO representing the invoice to add.
     * @return The DTO representing the newly added invoice.
     */
    @PostMapping("/invoices")
    public InvoiceDTO addInvoice(@RequestBody InvoiceDTO invoiceDTO) {
        return invoiceService.addInvoice(invoiceDTO);
    }

    /**
     * Updates an existing invoice.
     *
     * @param invoiceId  The ID of the invoice to update.
     * @param invoiceDTO The DTO representing the updated invoice information.
     * @return The DTO representing the updated invoice.
     */
    @PutMapping("/invoices/{invoiceId}")
    public InvoiceDTO updateInvoice(@PathVariable Long invoiceId, @RequestBody InvoiceDTO invoiceDTO) {
        return invoiceService.updateInvoice(invoiceId, invoiceDTO);
    }

    /**
     * Retrieves all invoices based on the provided filter criteria.
     *
     * @param invoiceFilter The filter criteria for retrieving invoices.
     * @return A list of DTOs representing the retrieved invoices.
     */
    @GetMapping("/invoices")
    public List<InvoiceDTO> getInvoices(InvoiceFilter invoiceFilter) {
        return invoiceService.getAll(invoiceFilter);
    }

    /**
     * Deletes an invoice.
     *
     * @param invoiceId The ID of the invoice to delete.
     */
    @DeleteMapping("/invoices/{invoiceId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteInvoice(@PathVariable Long invoiceId) {
        invoiceService.removeInvoice(invoiceId);
    }

    /**
     * Retrieves statistics about invoices.
     *
     * @return The DTO representing the invoice statistics.
     */
    @GetMapping("/invoices/statistics")
    public InvoiceStatisticDTO getInvoiceStatistics() {
        return invoiceService.getInvoiceStatistics();
    }

    /**
     * Retrieves an invoice by ID.
     *
     * @param invoiceId The ID of the invoice to retrieve.
     * @return The DTO representing the retrieved invoice.
     */
    @GetMapping("/invoices/{invoiceId}")
    public InvoiceDTO getInvoice(@PathVariable Long invoiceId) {
        return invoiceService.getInvoiceById(invoiceId);
    }
}