package cz.itnetwork.service;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.dto.InvoiceStatisticDTO;
import cz.itnetwork.entity.filter.InvoiceFilter;

import java.util.List;


public interface InvoiceService {
    InvoiceDTO addInvoice(InvoiceDTO invoiceDTO);
    void removeInvoice(long id);
    List<InvoiceDTO> getAll(InvoiceFilter invoiceFilter);
    InvoiceDTO getInvoiceById(long id);

    InvoiceStatisticDTO getInvoiceStatistics();

    InvoiceDTO updateInvoice(long invoiceId, InvoiceDTO invoiceDTO);


}
